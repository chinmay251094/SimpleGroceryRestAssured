package products;

import base.BaseTest;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.greaterThan;

public class ProductTest extends BaseTest {

    private static int firstProductId;

    @Test(priority = 1)
    public void getAllProducts() {
        Response response = given()
                .spec(reqSpec)
                .when()
                .get("/products");

        response.then()
                .spec(resSpec)
                .body("size()", greaterThan(0));

        firstProductId = response.jsonPath().getInt("[0].id");
        System.out.println("Fetched First Product ID: " + firstProductId);
    }

    @Test(priority = 2, dependsOnMethods = "getAllProducts")
    public void getProductById() {
        given()
                .spec(reqSpec)
                .when()
                .get("/products/" + firstProductId)
                .then()
                .spec(resSpec)
                .body("id", equalTo(firstProductId));
    }
}