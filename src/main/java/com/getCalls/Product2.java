package com.getCalls;

import static io.restassured.RestAssured.*;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

import static  org.hamcrest.Matchers.*;


public class Product2 {
	
	
	@Test
	public void getPrdAPIs() {
		
		RestAssured.baseURI="https://fakestoreapi.com";
		
		given()
			.when()
				.get("/products")
				.then()
					.statusCode(200);
		
	}

	
	@Test
public void getPrdAPIs2() {
		
		RestAssured.baseURI="https://fakestoreapi.com";
		
		given().log().all()
			.when().log().all()
				.get("/products")
				.then()
					.assertThat()
					
					.statusCode(200)
						.and()
							.body("$.size()", equalTo(20))
								.and()
									.statusLine(equalTo("HTTP/1.1 200 O"));
		
	}
	
	@Test
public void getPrdAPIs3() {
		
		RestAssured.baseURI="https://fakestoreapi.com";
		
		given().log().all()
			.when().log().all()
				.get("/products")
				.then().log().all()
					.assertThat()
					
					.statusCode(200)
						.and()
							.body("$.size()", equalTo(20))
								.and()
									.statusLine(equalTo("HTTP/1.1 200 O"))
										.and()
											.contentType(ContentType.JSON);
		
	}
}
