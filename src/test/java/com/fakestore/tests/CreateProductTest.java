package com.fakestore.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.fakestore.base.BaseApiTest;
import com.fakestore.models.Product;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class CreateProductTest extends BaseApiTest {
	@Test
	public void createNewProduct() {
		log.info("Starting test: Create new product");
		Product myProduct = new Product(
				"backpack",
				888.99,
				"cute backpack",
				"https://i.pravatar.cc",
				"electronic"
		);
		
		Response response = RestAssured.given()
				.header("Content-Type", "application/json")
				.body(myProduct)
				.when()
				.post("/products")
				.then().extract().response();
		
		log.info("rresponse body: " + response.getBody().asPrettyString());
		Assert.assertEquals(response.getStatusCode(), 201);
		Assert.assertTrue(response.getBody().asString().contains("id"), "Response should contain an ID");
		log.info("Product Created Successfully!");
	}
}
