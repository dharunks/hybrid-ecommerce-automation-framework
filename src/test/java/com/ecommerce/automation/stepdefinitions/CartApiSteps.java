
package com.ecommerce.automation.stepdefinitions;

import java.util.HashMap;
import java.util.Map;

import org.testng.Assert;

import com.ecommerce.automation.config.ConfigReader;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import io.restassured.RestAssured;
import io.restassured.response.Response;

public class CartApiSteps {

    private Response cartResponse;
    private Response updateResponse;

    private String userId;
    private String productId;
    private int originalQuantity;

    private final String baseUrl =
            ConfigReader.getProperty("api.base.url");

    private final String email =
            ConfigReader.getProperty("test.email");

    private final String password =
            ConfigReader.getProperty("test.password");

    private final String loginEndpoint = "/api/v1/user/login";
    private final String cartEndpoint = "/api/v1/user/myCart/";
    private final String updateEndpoint =
            "/api/v1/user/update-cart-quantity";

    @Given("the user is authenticated and cart data is available")
    public void authenticatedUserAndCartDataAvailable() {

        // Login to the application
        Map<String, String> loginData = new HashMap<>();
        loginData.put("email", email);
        loginData.put("password", password);

        Response loginResponse = RestAssured
                .given()
                .baseUri(baseUrl)
                .contentType("application/json")
                .body(loginData)
                .post(loginEndpoint);

        Assert.assertEquals(
                loginResponse.getStatusCode(), 200,
                "Login failed. Check test credentials and backend."
        );

        userId = loginResponse.jsonPath().getString("data._id");

        Assert.assertNotNull(userId, "User ID was not returned.");

        // Retrieve the user's cart
        cartResponse = RestAssured
                .given()
                .baseUri(baseUrl)
                .get(cartEndpoint + userId);

        Assert.assertEquals(
                cartResponse.getStatusCode(), 200,
                "Unable to retrieve the user's cart."
        );

        // Get the first product from the cart
        productId = cartResponse.jsonPath()
                .getString("data[0].product._id");

        Integer quantity = cartResponse.jsonPath()
                .getInt("data[0].quantity");

        Assert.assertNotNull(
                productId,
                "The cart is empty or product ID is missing."
        );

        Assert.assertNotNull(
                quantity,
                "Product quantity is missing."
        );

        originalQuantity = quantity;
    }

    @When("I request the user's cart")
    public void requestUsersCart() {

        cartResponse = RestAssured
                .given()
                .baseUri(baseUrl)
                .get(cartEndpoint + userId);
    }

    @Then("the cart response status code should be {int}")
    public void verifyCartResponseStatusCode(int expectedStatus) {

        Assert.assertEquals(
                cartResponse.getStatusCode(),
                expectedStatus
        );
    }

    @Then("the cart response should contain the success message")
    public void verifyCartSuccessMessage() {

        Assert.assertEquals(
                cartResponse.jsonPath().getString("message"),
                "Successfully fetched user cart list"
        );
    }

    @Then("the cart response should contain cart data")
    public void verifyCartData() {

        Assert.assertNotNull(
                cartResponse.jsonPath().getList("data"),
                "Cart data should not be null."
        );
    }

    @When("I increase the quantity of a cart product by one")
    public void increaseCartProductQuantity() {

        Map<String, Object> updateData = new HashMap<>();
        updateData.put("userId", userId);
        updateData.put("productId", productId);
        updateData.put("quantity", originalQuantity + 1);

        updateResponse = RestAssured
                .given()
                .baseUri(baseUrl)
                .contentType("application/json")
                .body(updateData)
                .put(updateEndpoint);
    }

    @Then("the cart quantity update response status code should be {int}")
    public void verifyQuantityUpdateStatusCode(int expectedStatus) {

        Assert.assertEquals(
                updateResponse.getStatusCode(),
                expectedStatus
        );
    }

    @Then("the cart quantity update response should contain the success message")
    public void verifyQuantityUpdateMessage() {

        Assert.assertEquals(
                updateResponse.jsonPath().getString("message"),
                "Cart quatity updated successfully"
        );
    }

    @Then("I restore the original cart quantity")
    public void restoreOriginalCartQuantity() {

        Map<String, Object> restoreData = new HashMap<>();
        restoreData.put("userId", userId);
        restoreData.put("productId", productId);
        restoreData.put("quantity", originalQuantity);

        Response restoreResponse = RestAssured
                .given()
                .baseUri(baseUrl)
                .contentType("application/json")
                .body(restoreData)
                .put(updateEndpoint);

        Assert.assertEquals(
                restoreResponse.getStatusCode(),
                200,
                "Failed to restore the original cart quantity."
        );
    }
}
