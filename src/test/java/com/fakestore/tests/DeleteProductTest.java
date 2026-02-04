package com.fakestore.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.fakestore.base.BaseApiTest;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class DeleteProductTest extends BaseApiTest {
	@Test
	public void deleteProduct() {
		log.info("Starting test: Delete product");
		String productId = "6";
		Response response = RestAssured.given()
				.when()
				.delete("/carts/"+productId)
				.then().extract().response();
		
		log.info("Delete response:" + response.getBody().asString());
		Assert.assertEquals(response.getStatusCode(), 200);
		Assert.assertTrue(response.getBody().asString().contains(productId), "Delete ID mismatched");
		log.info("Product:" + productId + "deleted!");
	}

}
