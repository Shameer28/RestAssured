package O2_POST_API;

// This class demonstrates how to send a POST request with a JSON body using RestAssured

import org.json.JSONObject;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class Demo_01_JSON {
	@Test
	public void f() {
		// Set the base URI for the API
		RestAssured.baseURI = "https://dotesthere.com/api";

		// Create a request specification
		RequestSpecification req = RestAssured.given();

		// Set the request header to accept JSON
		req.header("Content-Type", "application/json");

		// Create a JSON object for the request body
		JSONObject reqParams = new JSONObject();

		// Add parameters to the JSON object
		reqParams.put("email", "VinDiesel786@hotmail.com");
		reqParams.put("first_name", "Bobby");
		reqParams.put("last_name", "Ronaldo");

		// Set the request body to the JSON string
		req.body(reqParams.toString());

		// Send the POST request to /users endpoint
		Response res = req.post("/users");

		// Get the status code from the response
		int statusCode = res.getStatusCode();

		// Print the response body
		System.out.println(res.getBody().asPrettyString());

		// Print the status code
		System.out.println(statusCode);

		// Assert that the status code is 201 (Created)
		Assert.assertEquals(statusCode, 201);
	}
}
