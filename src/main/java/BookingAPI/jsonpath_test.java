package BookingAPI;

import org.testng.annotations.Test;

import com.jayway.jsonpath.DocumentContext;
import com.jayway.jsonpath.JsonPath;

import io.restassured.RestAssured;

import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Spliterator;

public class jsonpath_test {
	
	@Test
	public void jsonTest1() {
		
		RestAssured.baseURI="https://fakestoreapi.com";
		 Response response = given()
				 	.when()
			.get("/products")
				.then()
					.assertThat()
						.statusCode(200)
							.and()
								.extract()
									.response();
		
		 System.out.println(response.prettyPrint());
		 
		 List<Object>object  = JsonPath.parse(response.asString()).read("$..[?(@.price>500)]");
		 System.out.println(object);
		 
		 for (Object i : object) {
			System.out.println(i);
		}
		 		 
	}
	
	
	@Test
	public void jsonpath2() {
		RestAssured.baseURI="https://fakestoreapi.com";
		 String asString = given()
				 	.when()
			.get("/products")
				.then()
					.assertThat()
						.statusCode(200)
							.and()
								.extract()
									.response().asString();
		 
//		 Number object = JsonPath.parse(asString).read("$..id");
//		 System.out.println(object);
		 
//		  Object object = JsonPath.parse(asString).read("$[?(@.category=='jewelery')]['title','price']");
//		 System.out.println(object);
		 
		 
		 List<Map<String, Object>> hmap = JsonPath.parse(asString).read("$[?(@.category=='jewelery')]['id','title','price']");
		 
		 
		 for(Map<String, Object> m: hmap) {
			 Integer objid =(Integer) m.get("id");
			 String obj = m.get("title").toString();
			 Number objpr =(Number) m.get("price");
			 System.out.println("id :"+objid);
			 System.out.println("title :"+obj);
			System.out.println("price :"+objpr);
			System.out.println("-------");
		 }
	}
	
	@Test
	public void minid() {
		RestAssured.baseURI="https://fakestoreapi.com";
		 String resString = given()
				 	.when()
			.get("/products")
				.then()
					.assertThat()
						.statusCode(200)
							.and()
								.extract()
									.response().asString();
		 
		 Object min = JsonPath.parse(resString).read("$..price.min()");
		 Object max = JsonPath.parse(resString).read("$..price.max()");
		 Object avg = JsonPath.parse(resString).read("$..price.avg()");
		 Object sum = JsonPath.parse(resString).read("$..price.sum()");
		 System.out.println("min :"+min);
		 System.out.println("max :"+max);
		 System.out.println("avg :"+avg);
		 System.out.println("sum :"+sum);
	}

	
	public void minind2() {
		
		System.out.println("after first commit");
	}
}
