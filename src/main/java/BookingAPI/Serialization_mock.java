package BookingAPI;

import static io.restassured.RestAssured.given;

import java.io.File;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import myResources.MyPojo_creds;

public class Serialization_mock {

	
	public String getRandomEmail() {
		
		return "api_user+"+System.currentTimeMillis()+"@gmail.com";
	}
	
	@Test
	public void getAuthTokenWith_POJO() {
		//serialization: pojo to json
		
		String randomEmail = getRandomEmail();
		System.out.println(randomEmail);
		RestAssured.baseURI="https://restful-booker.herokuapp.com";
		MyPojo_creds creds = new MyPojo_creds("admin", "password123");
		
		String mytoken = given().log().all()
					.contentType(ContentType.JSON)
					.body(creds)
				.when()
					.post("/auth")
						.then()
							.assertThat()
								.statusCode(200)
									.and()
										.extract()
											.path("token");
		
		System.out.println("token is=>"+mytoken );
	}
}
