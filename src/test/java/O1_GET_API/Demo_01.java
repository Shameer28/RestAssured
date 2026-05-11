package O1_GET_API;

// This class demonstrates various ways to print and inspect a GET response using RestAssured

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.response.ResponseBody;
import io.restassured.specification.RequestSpecification;

public class Demo_01 {
	@Test
	public void find() {
		// Send a GET request to the API endpoint
		Response response = RestAssured.get("https://dotesthere.com/api/users");

		// Get the response body
		ResponseBody<?> body = response.getBody();
		// Print the response body as a string
		String res = body.asString();
		System.out.println(res);

		System.out.println("\n===========================================================\n");

		// Print the response body using asString() (preferred way)
		System.out.println(response.getBody().asString());

		System.out.println("\n===========================================================\n");

		// Print the response body in a pretty format
		response.prettyPrint();
		System.out.println("\n===========================================================\n");

		// Get and print the session ID (if any)
		String id = response.getSessionId();
		System.out.println("Session ID: " + id);

		// Get and print the content type of the response
		String contentType = response.getContentType();
		System.out.println("Content Type: " + contentType);
	}

	@Test
	public void findById() {
		System.out.println("\n===============FIND BY ID================");
		RestAssured.baseURI = "https://dotesthere.com/api/users";

		RequestSpecification requestSpecification = RestAssured.given();

		Response response = requestSpecification.get("1");

		System.out.println(response.getBody().asPrettyString());

		System.out.println(response.getStatusCode());

	}

	@Test
	public void findAll() {
		System.out.println("\n===============FIND ALL================");
		RestAssured.baseURI = "https://dotesthere.com/api/users";

		RequestSpecification requestSpecification = RestAssured.given();

		Response response = requestSpecification.get();

		System.out.println(response.getBody().asPrettyString());

		System.out.println(response.getStatusCode());

	}

}