package BookingAPI;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

import static io.restassured.RestAssured.*;

import java.util.List;

import org.testng.annotations.Test;


public class InfoExtract {
	
	
	@Test
	public void getBooking2() {
		
		RestAssured.baseURI="https://dummyjson.com/products";
		
		JsonPath js = given()
			.when()
				.get()
					.then().log().all()
						.extract()
							.body()
								.jsonPath();
		
		List<String> str = js.get("products");
		System.out.println(str);
	}

}
