package utils;

import io.restassured.response.Response;
import static io.restassured.RestAssured.given;

import java.util.Base64;

public class TokenManager {
    private static String accessToken;

    public static String getToken() {
        if (accessToken == null) {
            accessToken = renewToken();
        }
        return accessToken;
    }

    private static String renewToken() {
        String clientId = ConfigLoader.get("client_id");
        String clientSecret = ConfigLoader.get("client_secret");
        String refreshToken = ConfigLoader.get("refresh_token");

        String encoded = Base64.getEncoder().encodeToString((clientId + ":" + clientSecret).getBytes());

        Response response = given()
                .baseUri(ConfigLoader.get("account_url"))
                .header("Authorization", "Basic " + encoded)
                .formParam("grant_type", "refresh_token")
                .formParam("refresh_token", refreshToken)
                .post("/api/token")
                .then().statusCode(200)
                .extract().response();

        return response.path("access_token");
    }
}
