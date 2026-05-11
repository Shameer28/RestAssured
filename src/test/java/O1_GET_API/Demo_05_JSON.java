package O1_GET_API;

import org.junit.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;

// This class demonstrates how to extract fields from a JSON response using RestAssured
public class Demo_05_JSON {
	@Test
	public void f() {
		// Send a GET request to a public API
		Response response = RestAssured.get("https://dotesthere.com/api/users/1");
		// Parse the JSON response
		JsonPath json = response.jsonPath();
		// Extract first name and last name from the JSON
		String firstName = json.getString("data.first_name");
		String lastName = json.getString("data.last_name");
		// Print the extracted names
		System.out.println("First Name: " + firstName);
		System.out.println("Last Name: " + lastName);
		// Print the full employee name
		System.out.println("Employee Name: " + json.getString("data.first_name") + " " + json.getString("data.last_name"));
		// Assert that the first name is as expected
		Assert.assertEquals("Ankur", firstName);
	}

}