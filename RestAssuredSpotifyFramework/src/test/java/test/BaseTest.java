package test;

import org.testng.annotations.BeforeClass;
import io.restassured.RestAssured;
import utils.ConfigLoader;

public class BaseTest {
    @BeforeClass
    public void setup() {
        RestAssured.baseURI = ConfigLoader.get("base_url");
    }
}
