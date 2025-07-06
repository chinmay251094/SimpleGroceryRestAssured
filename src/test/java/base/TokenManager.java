package base;

import io.restassured.response.Response;

import static base.BaseTest.reqSpec;
import static io.restassured.RestAssured.given;

public class TokenManager {
    private static String token;

    public static String getToken() {
        if (token == null) {
            token = createToken();
        }
        return token;
    }

    private static String createToken() {
        String requestBody = """
            {
              "clientName": "RestAssuredClient",
              "clientEmail": "chinmay@test.com"
            }
        """;

        Response response = given()
                .spec(reqSpec)  // Use BaseTest specification
                .body(requestBody)
                .post("/api-clients");

        response.then().statusCode(201);
        return response.jsonPath().getString("accessToken");
    }
}
