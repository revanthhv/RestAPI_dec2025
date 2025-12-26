package BookingAPI;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;
import java.io.File;
import java.util.Iterator;
import java.util.List;

public class BookingAPI_fetures {
	
	String tokenID;
	
	
	@BeforeMethod
	public void createToken() {
RestAssured.baseURI="https://restful-booker.herokuapp.com";
		
		 tokenID = given().log().all()
					.contentType(ContentType.JSON)
					.body(new File("./src/test/resource/myResources/TokenDetails.json"))
				.when()
					.post("/auth")
						.then()
							.assertThat()
								.statusCode(200)
									.and()
										.extract()
											.path("token");
		
		System.out.println("token is=>"+tokenID );
		
		
	}

	@Test 
	public void getBookingIds() {
		
		RestAssured.baseURI="https://restful-booker.herokuapp.com";

		Response response = given()
			.when()
				.get("/booking")
					.then()
						.assertThat()	
							.statusCode(200)
								.extract()
									.response();
		
		JsonPath js = response.jsonPath();
		List<Integer> list = js.getList("bookingid");
			
		for(Integer id: list) {
			System.out.println(id);
			Assert.assertNotNull(id);
		}
	}
	
	@Test
	public int createBooking() {
		RestAssured.baseURI="https://restful-booker.herokuapp.com";

		Integer id = given()
			.contentType(ContentType.JSON)
				.body(new File("./src/test/resource/myResources/Create bookiing details.json"))
					.when()
						.post("/booking")
							.then()
								.assertThat()
									.statusCode(200)
										.and()
											.extract()
												.jsonPath()
													.get("bookingid");
		
		System.out.println(id);
		return id;
	}
	
	@Test
public void getBookingId() {
		
		int newbookingid = createBooking();
		RestAssured.baseURI="https://restful-booker.herokuapp.com";

		 given().log().all()
		 	.contentType(ContentType.JSON)
				.pathParam("bookingid", newbookingid)
			.when()
				.get("/booking/{bookingid}")
					.then()
						.assertThat()	
							.statusCode(200)
								.and()
									.body("firstname", equalTo("Jim"))
										.body("bookingdates.checkin", equalTo("2018-01-01"));
						
		 System.out.println("Success");
	}
	
	@Test
	public void getBookingIDDetails() {
		int latestId = createBooking();
		
		RestAssured.baseURI="https://restful-booker.herokuapp.com";
		given()
			.contentType(ContentType.JSON)
				.pathParam("newbookingid", latestId)
					.when()
						.get("/booking/{newbookingid}")
							.then()
								.assertThat()
									.statusCode(200);
		System.out.println("yes");
	}
	
	
	@Test
	public void updateBooking() {
		
		int newbookingid = createBooking();
		Assert.assertNotNull(newbookingid);
		
		RestAssured.baseURI="https://restful-booker.herokuapp.com";
		given()
			.contentType(ContentType.JSON)
				.headers("Cookie", "token="+tokenID)
					.pathParam("bookingId", newbookingid)
						.body("{\r\n"
								+ "    \"firstname\" : \"Naveen\",\r\n"
								+ "    \"lastname\" : \"Automation\",\r\n"
								+ "    \"totalprice\" : 111,\r\n"
								+ "    \"depositpaid\" : true,\r\n"
								+ "    \"bookingdates\" : {\r\n"
								+ "        \"checkin\" : \"2018-01-01\",\r\n"
								+ "        \"checkout\" : \"2019-01-01\"\r\n"
								+ "    },\r\n"
								+ "    \"additionalneeds\" : \"Candle light dinner\"\r\n"
								+ "}")
					.when()
						.put("/booking/{bookingId}")
							.then()
								.assertThat()
									.statusCode(200);
	}
	
	
	@Test
	public void GetBooking() {
		RestAssured.baseURI="https://restful-booker.herokuapp.com";
//		int id=438;
		Response response = given().log().all()
			.contentType(ContentType.JSON)
				.pathParam("id", 438)
					.when()
						.get("/booking/{id}")
							.then().log().all()
								.assertThat()
									.statusCode(200)
										.extract()
											.response();
		
	}
	
	@Test
	public void partialUpdate() {
		RestAssured.baseURI="https://restful-booker.herokuapp.com";
		
		int currentid = createBooking();
		given()
			.contentType(ContentType.JSON)
				
					.header("cookie","token="+tokenID)
						.pathParam("bookingid", currentid)
						.body("{\n"
								+ "    \"firstname\" : \"API\",\n"
								+ "    \"lastname\" : \"Automation updated\"\n"
								+ "}")
						.when()
							.patch("/booking/{bookingid}")
								.then()
									.assertThat()
										.statusCode(200);
											
						
		
	}
	
	
	@Test
	public void deleteBooking() {
		RestAssured.baseURI="https://restful-booker.herokuapp.com";
		
		int currentbooking = createBooking();
		given()
			.contentType(ContentType.JSON)
				.header("cookie","token="+tokenID)
					.pathParam("bookingid", currentbooking)
					.when()
						.delete("/booking/{bookingid}")
							.then()
								.assertThat()
									.statusCode(201);
		
		System.out.println("deleted");
										
		
	}
}