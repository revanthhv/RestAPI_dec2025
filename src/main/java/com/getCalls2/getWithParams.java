package com.getCalls2;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.equalTo;

import java.util.HashMap;
import java.util.Map;

import org.testng.annotations.Test;

import io.restassured.RestAssured;

public class getWithParams {
	
//	gender=male&status=inactive
			
	@Test
public void getwith_QueryParams_1() {
		
 RestAssured.baseURI="https://gorest.co.in"; 
		
		given().log().all()
			.queryParam("name", "trivedi")
			.when()
				.get("/public/v2/users")
					.then().log().all()
						.assertThat()
							.statusCode(200);
				
	}

	@Test
	public void getwith_QueryParams_2() {
		
		 RestAssured.baseURI="https://gorest.co.in"; 
				
				given().log().all()
					.queryParam("name", "trivedi")
					.queryParam("status", "active")
					.when()
						.get("/public/v2/users")
							.then().log().all()
								.assertThat()
									.statusCode(200);
						
			}
	
	
	public void getwith_QueryParams_hashmap() {
		
		 RestAssured.baseURI="https://gorest.co.in"; 
		 
		 Map<String, String> queryParams = new HashMap<String, String>();
//		 queryParams.
				
				given().log().all()
					.queryParam("name", "trivedi")
					.queryParam("status", "active")
					.when()
						.get("/public/v2/users")
							.then().log().all()
								.assertThat()
									.statusCode(200);
						
			}
}
