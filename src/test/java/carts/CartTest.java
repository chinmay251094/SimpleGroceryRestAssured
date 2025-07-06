package carts;

import base.BaseTest;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.greaterThan;

public class CartTest extends BaseTest {

    private static String cartId;
    private static int productId;

    @Test(priority = 1)
    public void fetchProductIdForCartItem() {
        Response response = given()
                .spec(reqSpec)
                .when()
                .get("/products");

        productId = response.jsonPath().getInt("[0].id");
        Assert.assertTrue(productId > 0, "Product ID should be valid");
    }

    @Test(priority = 2)
    public void createCart() {
        Response response = given()
                .spec(reqSpec)
                .when()
                .post("/carts");

        response.then()
                .statusCode(201)
                .body("created", equalTo(true));

        cartId = response.jsonPath().getString("cartId");
        Assert.assertNotNull(cartId, "Cart ID should not be null");
    }

    @Test(priority = 3, dependsOnMethods = {"createCart"})
    public void addItemToCart() {
        String body = String.format("{productId: %d}", productId);

        given()
                .spec(reqSpec)
                .body(body)
                .when()
                .post("/carts/" + cartId + "/items")
                .then()
                .statusCode(201)
                .body("productId", equalTo(productId));
    }

    @Test(priority = 4, dependsOnMethods = {"addItemToCart"})
    public void getCartItems() {
        given()
                .spec(reqSpec)
                .when()
                .get("/carts/" + cartId + "/items")
                .then()
                .statusCode(200)
                .body("size()", greaterThan(0));
    }
}