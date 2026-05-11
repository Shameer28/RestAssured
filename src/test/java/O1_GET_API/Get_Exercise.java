package O1_GET_API;

// This class demonstrates how to send a GET request and print the response body using RestAssured

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.response.ResponseBody;

public class Get_Exercise {
	@Test
	public void f() {
		// Send a GET request to the API endpoint
		Response response = RestAssured.get("https://dotesthere.com/api/users?page=1&limit=10");

		// Get the response body
		ResponseBody<?> body = response.getBody();

		// Print the response body in a pretty format
		String res = body.prettyPrint();
		System.out.println(res);
	}
}
