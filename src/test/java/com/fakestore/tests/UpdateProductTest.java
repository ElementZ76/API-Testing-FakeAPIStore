package com.fakestore.tests;

import static org.testng.Assert.assertEquals;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.fakestore.base.BaseApiTest;
import com.fakestore.models.Product;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class UpdateProductTest extends BaseApiTest {
	@Test
	public void updateProduct() {
		log.info("Starting tesT: Update existing product");
		
		Product updatedData = new Product(
				"Updated name",
				999.99,
				"Updated via automation",
				"https://i.pravatar.cc", 
	            "shoes"
		);
		
		//sending PUT request. endpoint - /products/7
		Response response = RestAssured.given()
				.header("Content-Type", "application/json")
				.body(updatedData)
				.when()
				.put("/products/7")
				.then()
				.extract().response();
		
		log.info("Update response:" + response.getBody().asString());
		Assert.assertEquals(response.getStatusCode(), 200);
		
		String responseBody = response.getBody().asString();
		Assert.assertTrue(responseBody.contains("Updated name"), "Title was not updated!");
		
		log.info("Product 7 was updated successfully!");
		
	}
}
