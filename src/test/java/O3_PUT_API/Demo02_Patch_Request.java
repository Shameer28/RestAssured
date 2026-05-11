package O3_PUT_API;

import org.json.JSONObject;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

// This class demonstrates a PATCH request using REST-assured
public class Demo02_Patch_Request {

	@Test
	public void patchUpdate() {
		// Set the base URI for the API
		RestAssured.baseURI = "https://api.restful-api.dev/objects/ff8081819d82fab6019e0843eef21719";

		// Create a request specification
		RequestSpecification requestSpecification = RestAssured.given();

		// Add query parameter to the request
		requestSpecification.queryParam("id", "1");

		// Set request headers for Accept and Content-Type
		requestSpecification.header("Accept", "application/json");
		requestSpecification.header("Content-Type", "application/json");

		// Create a JSON object for the PATCH body
		JSONObject jsonObject = new JSONObject();
		jsonObject.put("name", "Apple Macbook");
		requestSpecification.body(jsonObject.toString());

		// Send the PATCH request
		Response response = requestSpecification.patch();

		// Print the response body
		System.out.println(response.getBody().asPrettyString());

		// Assert that the status code is 200 (OK)
		Assert.assertEquals(response.statusCode(), 200);
	}
}
