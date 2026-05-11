package O3_PUT_API;

import org.json.JSONObject;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

// This class demonstrates a simple PUT request using REST-assured
public class Demo01_Put_Request {
	@Test
	public void updateById() {
		// Set the base URI for the API
		RestAssured.baseURI = "https://dotesthere.com/api/users";

		// Create a request specification
		RequestSpecification reqSpec = RestAssured.given();

		// Set the request header to JSON
		reqSpec.header("Content-Type", "application/json");

		// Create a JSON object for the request body
		JSONObject jsonObject = new JSONObject();

		// Add parameters to the JSON object
		jsonObject.put("id", "1");
		jsonObject.put("email", "shameer181818@hotmail.com");
		jsonObject.put("first_name", "Murtaza");
		jsonObject.put("last_name", "Arham");
		jsonObject.put("job", "Store Manager");

		// Attach the JSON body to the request
		reqSpec.body(jsonObject.toString());

		// Send the PUT request to /1 endpoint
		Response res = reqSpec.put("/1");

		// Print the response body
		System.out.println(res.getBody().asPrettyString());

		// Assert that the status code is 200 (OK)
		Assert.assertEquals(res.statusCode(), 200);
	}
}
