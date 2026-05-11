package O1_GET_API;

// This class demonstrates how to use TestNG DataProvider to run tests with multiple sets of data

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class Demo_09_DataProvider {

	// DataProvider supplies test data (user IDs) to the test method
	@DataProvider(name = "users")
	public Object[][] users() {
		Object users[][] = new Object[][] { { 1 }, { 2 } };
		return users;
	}

	// Test method that uses the DataProvider
	@Test(dataProvider = "users")
	public void f(Integer id) {
		// Set the base URI for the API
		RestAssured.baseURI = "https://dotesthere.com/api";
		// Create a request specification
		RequestSpecification requestSpecification = RestAssured.given();

		// Send a GET request for the given user ID
		Response res = requestSpecification.get("/users/" + String.valueOf(id));
		// Print the status code
		System.out.println(res.statusCode());
		// Assert that the status code is 200 (OK)
		Assert.assertEquals(200, res.statusCode());
	}
}
