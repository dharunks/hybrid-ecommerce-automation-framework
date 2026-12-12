package com.ecommerce.automation.stepdefinitions;

import java.util.HashMap;
import java.util.Map;

import org.testng.Assert;

import com.ecommerce.automation.config.ConfigReader;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class UserApiSteps {

    private Response response;
    private String email;

    @Given("the user login API endpoint is available")
    public void userLoginApiEndpointIsAvailable() {
        email = ConfigReader.getProperty("test.email");
    }

    @When("I send a login request with valid credentials")
    public void sendLoginRequestWithValidCredentials() {

        String password = ConfigReader.getProperty("test.password");

        Map<String, String> requestBody = new HashMap<>();
        requestBody.put("email", email);
        requestBody.put("password", password);

        response = given()
                .contentType("application/json")
                .body(requestBody)
                .when()
                .post("/api/v1/user/login");
    }

    @When("I send a login request with an incorrect password")
    public void sendLoginRequestWithIncorrectPassword() {

        Map<String, String> requestBody = new HashMap<>();
        requestBody.put("email", email);
        requestBody.put("password", "WrongPassword123");

        response = given()
                .contentType("application/json")
                .body(requestBody)
                .when()
                .post("/api/v1/user/login");
    }

    @When("I send a login request with an unregistered email")
    public void sendLoginRequestWithUnregisteredEmail() {

        Map<String, String> requestBody = new HashMap<>();
        requestBody.put("email", "unknown_user_987@example.com");
        requestBody.put("password", "SomePassword123");

        response = given()
                .contentType("application/json")
                .body(requestBody)
                .when()
                .post("/api/v1/user/login");
    }

    @Then("the login response status code should be {int}")
    public void verifyLoginResponseStatusCode(int statusCode) {
        Assert.assertEquals(response.getStatusCode(), statusCode);
    }

    @Then("the login response should contain the user details")
    public void verifyLoginResponseUserDetails() {

        Assert.assertEquals(
                response.jsonPath().getString("message"),
                "User is sign in successfully"
        );

        Assert.assertEquals(
                response.jsonPath().getString("data.email"),
                email
        );

        Assert.assertNotNull(
                response.jsonPath().getString("data.username")
        );

        Assert.assertFalse(
                response.jsonPath().getString("data.username").isEmpty()
        );
    }

    @Then("the login response should contain authentication cookies")
    public void verifyAuthenticationCookies() {

        String accessToken = response.getCookie("accessToken");
        String refreshToken = response.getCookie("refreshToken");

        Assert.assertNotNull(accessToken, "Access token cookie is missing");
        Assert.assertNotNull(refreshToken, "Refresh token cookie is missing");

        Assert.assertFalse(accessToken.isEmpty());
        Assert.assertFalse(refreshToken.isEmpty());
    }

    @Then("the login response message should be {string}")
    public void verifyLoginResponseMessage(String expectedMessage) {

        Assert.assertEquals(
                response.jsonPath().getString("message"),
                expectedMessage
        );
    }
}