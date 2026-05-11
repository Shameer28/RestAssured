package O4_DEL_API;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class Demo_01_Delete_Request {
	@Test
	public void deleteById() {
		// Set the base URI for the REST API
		RestAssured.baseURI = "https://dotesthere.com/api/users";

		// Create a request specification
		RequestSpecification requestSpec = RestAssured.given();

		// Send a DELETE request to delete user with ID 1
		Response res = requestSpec.delete("/1");

		// Assert that the response status code is 200 (OK)
		Assert.assertEquals(res.getStatusCode(), 200);

	}
}
