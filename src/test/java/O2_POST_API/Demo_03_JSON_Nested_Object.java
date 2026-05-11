package O2_POST_API;

import org.json.JSONObject;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class Demo_03_JSON_Nested_Object {
	// Test method to send a POST request with a nested JSON object
	@Test
	public void f() {
		Response res = null; // Declare response variable

		// Set the base URI for REST Assured
		RestAssured.baseURI = "https://api.restful-api.dev";

		// Create a request specification
		RequestSpecification req = RestAssured.given();

		// Set the request header to accept JSON
		req.header("Content-Type", "application/json");

		// Create a nested JSON object for the 'data' field
		JSONObject nestedParam = new JSONObject();
		nestedParam.put("year", "Maham");
		nestedParam.put("price", "Butt");
		nestedParam.put("CPU model", "Intel Core i10");
		nestedParam.put("Hard disk size", "2 TB");

		// Create the main JSON object and add the nested object
		JSONObject reqParams = new JSONObject();
		reqParams.put("name", "HP Laptop10 Pro Max");
		reqParams.put("data", nestedParam);

		// Set the request body to the JSON string
		req.body(reqParams.toString());

		// Send the POST request to /objects endpoint
		res = req.post("/objects");

		// Get and print the status code from the response
		int statusCode = res.getStatusCode();
		System.out.println(statusCode);

		// Print the response body
		System.out.println(res.getBody().asPrettyString());

		// Assert that the status code is 200 (OK)
		Assert.assertEquals(statusCode, 200);

	}
}
