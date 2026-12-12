
package com.ecommerce.automation.tests.api;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.ecommerce.automation.api.ApiBase;
import com.ecommerce.automation.config.ConfigReader;

import io.restassured.response.Response;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class WishlistApiTest extends ApiBase {

    private String userId;

    @BeforeClass
    public void setupWishlistData() {

        String email = ConfigReader.getProperty("test.email");
        String password = ConfigReader.getProperty("test.password");

        Response loginResponse =
            given()
                .contentType("application/json")
                .body("{\"email\":\"" + email +
                      "\",\"password\":\"" + password + "\"}")
            .when()
                .post("/api/v1/user/login")
            .then()
                .statusCode(200)
                .extract()
                .response();

        userId = loginResponse.jsonPath().getString("data._id");

        System.out.println("User ID retrieved successfully");
    }

    @Test
    public void testGetUserWishlist() {

        Response response =
            given()
                .pathParam("userId", userId)
            .when()
                .get("/api/v1/products/myWishlist/{userId}");

        response.then()
            .statusCode(200)
            .body("message",
                equalTo("Successfully get the user wishlist"))
            .body("data", notNullValue());

        System.out.println("Get Wishlist API test passed");
        System.out.println("Wishlist response:");
        System.out.println(response.asPrettyString());
    }
    

@Test
public void testAddExistingProductToWishlist() {

    // Get the current wishlist
    Response beforeResponse =
        given()
            .pathParam("userId", userId)
        .when()
            .get("/api/v1/products/myWishlist/{userId}")
        .then()
            .statusCode(200)
            .extract()
            .response();

    int beforeCount =
        beforeResponse.jsonPath().getList("data").size();

    // Get an existing product ID
    String productId =
        beforeResponse.jsonPath().getString("data[0]._id");

    // Try adding the same product again
    given()
        .contentType("application/json")
        .body("{"
            + "\"userId\":\"" + userId + "\","
            + "\"productId\":\"" + productId + "\""
            + "}")
    .when()
        .post("/api/v1/products/addToWishlist")
    .then()
        .statusCode(200)
        .body("message",
            equalTo("Successfully added to the wishlist"));

    // Get wishlist again
    Response afterResponse =
        given()
            .pathParam("userId", userId)
        .when()
            .get("/api/v1/products/myWishlist/{userId}")
        .then()
            .statusCode(200)
            .extract()
            .response();

    int afterCount =
        afterResponse.jsonPath().getList("data").size();

    // Verify duplicate was not added
    org.testng.Assert.assertEquals(
        afterCount,
        beforeCount,
        "Duplicate product was added to wishlist!"
    );

    System.out.println("Duplicate wishlist prevention test passed");
    System.out.println("Wishlist count before: " + beforeCount);
    System.out.println("Wishlist count after: " + afterCount);
}

}
