package O1_GET_API;

// This class demonstrates how to check status code and status line from a response using RestAssured

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class Demo_02_Status {
	@Test
	public void f() {
		// Set the base URI for the API
		RestAssured.baseURI = "https://dotesthere.com/api";

		// Create a request specification
		RequestSpecification spec = RestAssured.given();
		// Send a GET request to /users endpoint
		Response response = spec.get("/users");

		// Print the response body in a pretty format
		System.out.println(response.getBody().asPrettyString());

		// Get and print the status code
		int statusCode = response.getStatusCode();
		System.out.println("Status Code: " + statusCode);

		// Get and print the status line
		String statusLine = response.getStatusLine();
		System.out.println("Status Line: " + statusLine);
		System.out.println("\n===========================================================\n");
	}
}
