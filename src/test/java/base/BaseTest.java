package base;

import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.filter.log.LogDetail;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import org.testng.annotations.BeforeClass;

public class BaseTest {
    protected static RequestSpecification reqSpec;
    protected static ResponseSpecification resSpec;

    protected static final String BASE_URL = "https://simple-grocery-store-api.glitch.me";

    @BeforeClass
    public void setupSpec() {
        RestAssured.baseURI = BASE_URL;

        reqSpec = new RequestSpecBuilder()
                .setBaseUri(BASE_URL)
                .addHeader("Content-Type", "application/json")
                .log(LogDetail.ALL)
                .build();

        resSpec = new ResponseSpecBuilder()
                .expectStatusCode(200)
                .log(LogDetail.BODY)
                .build();
    }
}
