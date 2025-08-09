package restAssuredIntro;

import org.testng.annotations.Test;

import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

public class ParsingJSONResponse {
	
	@Test
	void testJSONResponse()
	{
		given()
			.contentType("application/json")
		.when()
			.get("http://localhost:3000/students")
		.then()
			.statusCode(200)
			.header("Content-Type","application/json; charset=utf-8")
			.body("students[1].phone",equalTo("555555"));
			
		
	}

}
