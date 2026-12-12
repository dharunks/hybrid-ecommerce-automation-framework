package com.ecommerce.automation.api;

import com.ecommerce.automation.config.ConfigReader;
import io.restassured.RestAssured;

public class ApiBase {

    static {
        RestAssured.baseURI =
                ConfigReader.getProperty("api.base.url");
    }
}