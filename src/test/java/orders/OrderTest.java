package orders;

import base.BaseTest;
import base.TokenManager;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class OrderTest extends BaseTest {

    private static String cartId;
    private static int productId;
    private static String orderId;

    @Test(priority = 1)
    public void prepareCartAndToken() {
        // Fetch product
        Response productResponse = given().spec(reqSpec)
                .get("/products");
        productId = productResponse.jsonPath().getInt("[0].id");

        // Create cart
        Response cartResponse = given().spec(reqSpec)
                .post("/carts");
        cartId = cartResponse.jsonPath().getString("cartId");

        // Add product to cart
        String addItemBody = String.format("{\"productId\": %d}", productId);
        given()
                .spec(reqSpec)
                .body(addItemBody)
                .post("/carts/" + cartId + "/items")
                .then().statusCode(201);
    }

    @Test(priority = 2, dependsOnMethods = "prepareCartAndToken")
    public void createOrderUsingToken() {
        String token = TokenManager.getToken();
        String body = String.format("""
            {
              "cartId": "%s",
              "customerName": "Chinmay QA"
            }
        """, cartId);

        Response response = given()
                .spec(reqSpec)
                .header("Authorization", "Bearer " + token)
                .body(body)
                .post("/orders");

        response.then()
                .statusCode(201)
                .body("created", equalTo(true));

        orderId = response.jsonPath().getString("orderId");
        Assert.assertNotNull(orderId, "Order ID should not be null");
    }
}
