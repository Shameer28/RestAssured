package O1_GET_API;

// This class demonstrates how to parse a JSON response and extract a list of values using RestAssured

import java.util.List;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;

public class Demo_06_JSON {
	@Test
	public void f() {
		// Send a GET request to the API endpoint
		Response res = RestAssured.get("https://dotesthere.com/api/users");
		// Parse the JSON response
		JsonPath jPath = res.jsonPath();

		// Extract the list of first names from the response
		List<Object> names = jPath.getList("data.first_name");
		// Sort the list
		names.sort(null);

		// Print the total number of students
		System.out.println("Total Number of Students: " + names.size() + "\n");

		// Print the list of names
		System.out.println("Names of Students are: " + names + "\n");

		// Print each name individually
		for (Object name : names) {
			System.out.println(name);
		}
	}
}
