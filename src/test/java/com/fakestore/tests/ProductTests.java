package com.fakestore.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.fakestore.base.BaseApiTest;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class ProductTests extends BaseApiTest {
	@Test
	public void getAllProducts() {
		Response response = RestAssured.given()
				.when()
				.get("/products")
				.then()
				.extract().response();
		log.info("Status Code Received:" + response.getStatusCode());
		Assert.assertEquals(response.getStatusCode(), 200);
        log.info("Assertion Passed: Status is 200");
	}
	
}
