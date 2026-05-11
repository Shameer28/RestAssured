package O1_GET_API;

// This class demonstrates how to retrieve and print all headers from a response using RestAssured

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.response.Response;

public class Demo_04_Headers {
	@Test
	public void f() {
		// Send a GET request to the API endpoint
		Response res = RestAssured.get("https://dotesthere.com/api/users/1");

		// Get all headers from the response
		Headers allHeaders = res.getHeaders();

		// Print each header's name and value
		for (Header header : allHeaders) {
			System.out.println("Key " + header.getName() + " Value " + header.getValue());
		}
	}
}
