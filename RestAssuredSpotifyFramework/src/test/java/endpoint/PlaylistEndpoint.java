package endpoint;

import io.restassured.response.Response;
import payload.PlaylistRequest;
import utils.TokenManager;
import utils.ConfigLoader;

import static io.restassured.RestAssured.given;

public class PlaylistEndpoint {
    private static final String BASE_URL = ConfigLoader.get("base_url");

    public static Response createPlaylist(String userId, PlaylistRequest request) {
        return given()
                .baseUri(BASE_URL)
                .basePath("/v1/users/" + userId + "/playlists")
                .header("Authorization", "Bearer " + TokenManager.getToken())
                .contentType("application/json")
                .body(request)
                .post();
    }

    public static Response getPlaylist(String playlistId) {
        return given()
                .baseUri(BASE_URL)
                .basePath("/v1/playlists/" + playlistId)
                .header("Authorization", "Bearer " + TokenManager.getToken())
                .get();
    }
}
