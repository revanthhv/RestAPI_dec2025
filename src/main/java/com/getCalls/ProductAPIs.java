package com.getCalls;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.ValidatableResponse;

import static io.restassured.RestAssured.*;

import static org.hamcrest.Matchers.*;




public class ProductAPIs {
	
	@Test
	public void getproductTest() {
		RestAssured.baseURI="https://fakestoreapi.com/";
		
		ValidatableResponse statusCode = given().log().all().
		
		get("/users")
			.then().log().all()
				.assertThat()
					.statusCode(200);
				
		
		
		System.out.println(statusCode);
	}

	
	public void getproductTest2() {
		RestAssured.baseURI="https://fakestoreapi.com/";
		
		 given().log().all().
		
		get("/users")
			.then().log().all()
				.assertThat()
					.statusCode(200).and()
						.body("$.size()", equalTo(30));
				
		
		
	}
}
