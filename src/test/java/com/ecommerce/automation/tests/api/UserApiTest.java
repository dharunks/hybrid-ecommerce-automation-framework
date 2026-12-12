
package com.ecommerce.automation.tests.api;

import org.testng.annotations.Test;

import org.testng.Assert;

import com.ecommerce.automation.api.ApiBase;
import com.ecommerce.automation.config.ConfigReader;

import io.restassured.response.Response;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class UserApiTest extends ApiBase {

    @Test
    public void testLoginWithValidCredentials() {

        String email =
            ConfigReader.getProperty("test.email");

        String password =
            ConfigReader.getProperty("test.password");

        Response response =
            given()
                .contentType("application/json")
                .body("{\"email\":\"" + email +
                      "\",\"password\":\"" + password + "\"}")
            .when()
                .post("/api/v1/user/login");

        response.then()
            .statusCode(200)
            .body("message",
                  equalTo("User is sign in successfully"))
            .body("data.email", equalTo(email))
            .body("data.username", not(emptyOrNullString()));

        System.out.println("Login API test passed");
        
        String accessToken = response.getCookie("accessToken");
        String refreshToken = response.getCookie("refreshToken");

        Assert.assertNotNull(accessToken, "Access token cookie is missing");
        Assert.assertNotNull(refreshToken, "Refresh token cookie is missing");

        Assert.assertFalse(accessToken.isEmpty());
        Assert.assertFalse(refreshToken.isEmpty());

        System.out.println("Access token cookie received");
        System.out.println("Refresh token cookie received");
    }
    
    @Test
    public void testLoginWithInvalidPassword() {

        String email = ConfigReader.getProperty("test.email");

        given()
            .contentType("application/json")
            .body("{\"email\":\"" + email +
                  "\",\"password\":\"WrongPassword123\"}")
        .when()
            .post("/api/v1/user/login")
        .then()
            .statusCode(401)
            .body("message", equalTo("Password is incorrect"));
    }

    @Test
    public void testLoginWithUnregisteredEmail() {

        given()
            .contentType("application/json")
            .body("{\"email\":\"unknown_user_987@example.com\"," +
                  "\"password\":\"SomePassword123\"}")
        .when()
            .post("/api/v1/user/login")
        .then()
            .statusCode(401)
            .body("message",
                  equalTo("User not found or invalid credentials"));
    }

    @Test
    public void testLoginWithMissingEmail() {

        given()
            .contentType("application/json")
            .body("{\"password\":\"SomePassword123\"}")
        .when()
            .post("/api/v1/user/login")
        .then()
            .statusCode(400)
            .body("message", equalTo("Email not found"));
    }

    @Test
    public void testLoginWithMissingPassword() {

        String email = ConfigReader.getProperty("test.email");

        given()
            .contentType("application/json")
            .body("{\"email\":\"" + email + "\"}")
        .when()
            .post("/api/v1/user/login")
        .then()
            .statusCode(400)
            .body("message", equalTo("Password not found"));
    }
}
