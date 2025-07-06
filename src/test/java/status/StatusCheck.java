package status;

import base.BaseTest;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class StatusCheck extends BaseTest {
    @Test
    public void testCheckStatus() {
        Response response = given()
                .spec(reqSpec)
                .when()
                .get("/status");

        // Extract status from JSON response
        String status = response.jsonPath().getString("status");
        System.out.println("API Status: " + status);

        // Assertion
        Assert.assertEquals(status, "UP", "API status should be UP");
    }
}
