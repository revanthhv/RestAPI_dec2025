package com.getCalls2;

import org.testng.Assert;
import org.testng.annotations.Test;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import myResources.MyPojo_creds;

import static io.restassured.RestAssured.*;

import java.io.File;

public class CreateToken {

	
	@Test
	public void createtoken_withbody() {
		
		RestAssured.baseURI="https://restful-booker.herokuapp.com";
		
		String tokenID = given()
					.contentType(ContentType.JSON)
			.body("{\n"
					+ "    \"username\" : \"admin\",\n"
					+ "    \"password\" : \"password123\"\n"
					+ "}")
				.when()
					.post("/auth")
						.then()
							.assertThat()
								.statusCode(200)
									.and()
										.extract()
											.path("token");
		
		System.out.println("token is=>"+tokenID );
		Assert.assertNotNull(tokenID);
	}
	
	@Test
	public void createtoken_withJsonFile() {
		
		RestAssured.baseURI="https://restful-booker.herokuapp.com";
		
		String tokenID = given().log().all()
					.contentType(ContentType.JSON)
					.body(new File("./src/test/resource/TokenDetails.json"))
				.when()
					.post("/auth")
						.then()
							.assertThat()
								.statusCode(200)
									.and()
										.extract()
											.path("token");
		
		System.out.println("token is=>"+tokenID );
		Assert.assertNotNull(tokenID);
	}
	
	
	
	@Test
	public void createtoken_withPojo() {
		
		RestAssured.baseURI="https://restful-booker.herokuapp.com";
		
		MyPojo_creds creds = new MyPojo_creds("admin", "password123") ;
		String tokenID = given().log().all()
					.contentType(ContentType.JSON)
					.body(creds) //pojo to json : serialization : jackson libs but in Playwright we have automatic object mapper
				.when()
					.post("/auth")
						.then()
							.assertThat()
								.statusCode(200)
									.and()
										.extract()
											.path("token");
		
		System.out.println("token is=>"+tokenID );
		Assert.assertNotNull(tokenID);
		
		//deserialization json to pojo
	}
}
