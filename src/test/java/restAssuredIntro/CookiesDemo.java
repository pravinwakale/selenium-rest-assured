package restAssuredIntro;

import org.testng.annotations.Test;

import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import java.util.Map;

public class CookiesDemo {
	
	//@Test
	void testCookies()
	{
		given()
			.when()
				.get("https://www.google.com/")
			.then()
				.cookie("AEC","ARSKqsKEgA5-Uyb8KGUwj8PKqfyK6qsjiqPKjT2ouPatXdrCnwZd6eYCpRs")
				.log().all();
	}
	
		@Test
		void getCookiesInfo()
		{
			Response res=given()
				.when()
					.get("https://www.google.com/");
			String cookie_value=res.getCookie("AEC");
			System.out.println(cookie_value);	
		}
		
		@Test
		void getAllCookiesInfo()
		{
			Response res=given()
				.when()
					.get("https://www.google.com/");
			Map<String,String> cookie_values=res.getCookies();
			System.out.println(cookie_values.keySet());
			
			for(String k:cookie_values.keySet())
			{
				String cookie_value=res.getCookie(k);
				System.out.println(cookie_value);
			}
			
		}
		
		//@Test
		void getHeaders()
		{
			given()
				.when()
					.get("https://www.google.com/")
				.then()
					.header("Content-Type","text/html; charset=ISO-8859-1")
					.header("Content-Encoding","gzip")
					.header("Server","gws");
			
		}
		
		//@Test
		void getAllHeaders()
		{
			Response res=given()
				.when()
					.get("https://www.google.com/");
			
			//get single header
//			String headerValue=res.getHeader("Content-Type");
//			System.out.println(headerValue);
			
			//Get all headers
			Headers headers=res.getHeaders();
			for(Header hd:headers)
			{
				System.out.println(hd.getName()+" "+hd.getValue());
			}

}
}
