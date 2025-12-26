package com.getCalls2;



import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;
 

public class Get_File {
	
	@BeforeMethod
	public void GetUri() {
		RestAssured.baseURI="https://dummy.restapiexample.com"; 
	}
	
	@Test
	public void getFiles_1() {
		
		
		
		given().log().all()
			.when()
				.get("/api/v1/employees")
				.then().log().all()
					.statusCode(200)
						.and()	
							.statusLine("HTTP/1.1 200 OK")
								.and()
									.contentType(ContentType.JSON);
	}

	
	@Test
public void getFiles_2() {
		
//		RestAssured.baseURI="https://dummy.restapiexample.com"; 
		
		given().log().all()
			.when()
				.get("/api/v1/employees")
				.then().log().all()
					.statusCode(200)
						.and()	
							.statusLine("HTTP/1.1 200 OK")
								.and()
									.assertThat()
										.body("$.size()", equalTo(4) );
	}
}
