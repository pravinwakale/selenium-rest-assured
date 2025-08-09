package restAssuredIntro;

import org.testng.annotations.Test;

import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

public class bookAPI {
	
	
	@Test(priority=1)
	public void testBookAPI()
	{
	
	given()
	.when()
		.get("http://localhost:3000/books")
	.then()
		.header("Content-Type", "application/json; charset=utf-8")
		.log().all();
	}

}
