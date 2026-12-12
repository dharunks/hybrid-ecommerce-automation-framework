
package com.ecommerce.automation.stepdefinitions;

import org.testng.Assert;

import com.ecommerce.automation.config.ConfigReader;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

import io.restassured.RestAssured;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

import java.util.List;

public class ProductApiSteps {

    private Response response;
    
    private String productId;
    
    private Response searchResponse;
    private String searchQuery;

    @Given("the product API endpoint is available")
    public void theProductApiEndpointIsAvailable() {

        RestAssured.baseURI =
                ConfigReader.getProperty("api.base.url");

        Assert.assertNotNull(
                RestAssured.baseURI,
                "API base URL is not configured"
        );
    }

    @When("I send a GET request to retrieve all products")
    public void sendGetRequestToRetrieveAllProducts() {

        response =
                given()
                    .header("Content-Type", "application/json")
                .when()
                    .get("/api/v1/products");
    }

    @Then("the API response status code should be 200")
    public void verifyApiResponseStatusCode() {

        Assert.assertEquals(
                response.getStatusCode(),
                200,
                "Unexpected API status code"
        );
    }

    @Then("the response should contain a list of products")
    public void verifyResponseContainsProducts() {

        Assert.assertEquals(
                response.jsonPath().getInt("statusCode"),
                200
        );

        Assert.assertEquals(
                response.jsonPath().getString("message"),
                "successfully fetched all products"
        );

        Assert.assertFalse(
                response.jsonPath().getList("data").isEmpty(),
                "Product list is empty"
        );

        Assert.assertNotNull(
                response.jsonPath().getString("data[0].name")
        );

        Assert.assertTrue(
                response.jsonPath().getDouble("data[0].price") > 0
        );

        Assert.assertNotNull(
                response.jsonPath().getString("data[0].category")
        );

        System.out.println("API Response:");
        System.out.println(response.asPrettyString());
    }
    

	@When("I retrieve a product ID and request its details")
	public void retrieveProductIdAndRequestDetails() {
	
	    // Fetch all products
	    Response allProductsResponse =
	            given()
	            .when()
	                .get("/api/v1/products");
	
	    Assert.assertEquals(allProductsResponse.getStatusCode(), 200);
	
	    // Extract first product ID
	    productId = allProductsResponse.jsonPath()
	            .getString("data[0]._id");
	
	    Assert.assertNotNull(productId, "Product ID is null");
	
	    System.out.println("Testing Product ID: " + productId);
	
	    // Fetch product details
	    response =
	            given()
	                .pathParam("id", productId)
	            .when()
	                .get("/api/v1/products/product-details/{id}");
	}
	
	@Then("the product details response status code should be 200")
	public void verifyProductDetailsStatusCode() {
	
	    Assert.assertEquals(
	            response.getStatusCode(),
	            200,
	            "Product details API failed"
	    );
	}
	
	@Then("the product details should contain valid information")
	public void verifyProductDetailsInformation() {
	
	    Assert.assertEquals(
	            response.jsonPath().getString("data._id"),
	            productId
	    );
	
	    Assert.assertNotNull(
	            response.jsonPath().getString("data.name")
	    );
	
	    Assert.assertTrue(
	            response.jsonPath().getDouble("data.price") > 0
	    );
	
	    System.out.println("Product details validated successfully");
	}

	@When("I request product details using an invalid ID")
	public void requestProductDetailsUsingInvalidId() {
	    response = given()
	        .pathParam("id", "12345")
	    .when()
	        .get("/api/v1/products/product-details/{id}");
	}

	@Then("the invalid product response status code should be 500")
	public void verifyInvalidProductResponseStatusCode() {
	    Assert.assertEquals(response.getStatusCode(), 500);
	}

	@Then("the response should contain an invalid product ID error")
	public void verifyInvalidProductIdError() {
	    Assert.assertEquals(response.jsonPath().getBoolean("success"), false);

	    Assert.assertTrue(
	        response.jsonPath().getString("message")
	            .contains("Cast to ObjectId failed")
	    );
	}
	
	@When("I search for products using the query {string}")
	public void searchProductsUsingQuery(String query) {
	    searchQuery = query;

	    searchResponse = given()
	            .queryParam("query", query)
	            .when()
	            .get("/api/v1/products/suggestions");
	}

	@When("I search for products using an empty query")
	public void searchProductsUsingEmptyQuery() {
	    searchQuery = "";

	    searchResponse = given()
	            .queryParam("query", "")
	            .when()
	            .get("/api/v1/products/suggestions");
	}

	@Then("the product search response status code should be {int}")
	public void verifyProductSearchStatusCode(int statusCode) {
	    Assert.assertEquals(searchResponse.getStatusCode(), statusCode);
	}

	@Then("the response should contain matching product suggestions")
	public void verifyMatchingProductSuggestions() {
	    List<String> names =
	            searchResponse.jsonPath().getList("name", String.class);

	    Assert.assertNotNull(names);
	    Assert.assertFalse(names.isEmpty());

	    for (String name : names) {
	        Assert.assertTrue(
	                name.toLowerCase().contains(searchQuery.toLowerCase()),
	                "Unexpected product suggestion: " + name
	        );
	    }
	}

	@Then("the response should contain at most {int} suggestions")
	public void verifyMaximumSuggestions(int maximum) {
	    List<Object> suggestions = searchResponse.jsonPath().getList("$");

	    Assert.assertTrue(
	            suggestions.size() <= maximum,
	            "Suggestions exceeded the maximum limit"
	    );
	}

	@Then("the response should contain an empty suggestions list")
	public void verifyEmptySuggestionsList() {
	    List<Object> suggestions = searchResponse.jsonPath().getList("$");

	    Assert.assertNotNull(suggestions);
	    Assert.assertTrue(suggestions.isEmpty());
	}
}
