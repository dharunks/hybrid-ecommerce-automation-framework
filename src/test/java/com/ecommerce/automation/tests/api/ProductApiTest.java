package com.ecommerce.automation.tests.api;

import org.testng.annotations.Test;

import com.ecommerce.automation.api.ApiBase;

import io.restassured.response.Response;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class ProductApiTest extends ApiBase {

    @Test
    public void testGetAllProducts() {

        Response response =
            given()
                .header("Content-Type", "application/json")

            .when()
                .get("/api/v1/products")

            .then()
                .extract()
                .response();

        System.out.println("Status Code: " + response.getStatusCode());
        System.out.println("Response Body:");
        System.out.println(response.asPrettyString());

        response.then()
        .statusCode(200)
        .body("statusCode", equalTo(200))
        .body("message", equalTo("successfully fetched all products"))
        .body("data", not(empty()))
        .body("data[0].name", not(emptyOrNullString()))
        .body("data[0].price", greaterThan(0))
        .body("data[0].category", not(emptyOrNullString()));
    }
    
    @Test
    public void testGetProductById() {

        // First, fetch all products
        Response allProductsResponse =
            given()
            .when()
                .get("/api/v1/products")
            .then()
                .statusCode(200)
                .extract()
                .response();

        // Extract the first product ID
        String productId =
            allProductsResponse.jsonPath().getString("data[0]._id");

        System.out.println("Testing Product ID: " + productId);

        // Fetch product details using the ID
        given()
            .pathParam("id", productId)

        .when()
            .get("/api/v1/products/product-details/{id}")

        .then()
            .statusCode(200)
            .body("data._id", equalTo(productId))
            .body("data.name", not(emptyOrNullString()))
            .body("data.price", greaterThan(0));
    }
    
    @Test
    public void testGetProductByInvalidId() {

        String invalidId = "12345";

        Response response =
            given()
                .pathParam("id", invalidId)
            .when()
                .get("/api/v1/products/product-details/{id}");

        response.then()
            .statusCode(500)
            .body("success", equalTo(false))
            .body("message", containsString("Cast to ObjectId failed"));

        System.out.println("Invalid ID test completed");
    }
}