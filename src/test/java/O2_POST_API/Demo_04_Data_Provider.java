package O2_POST_API;

import org.json.JSONObject;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

// This class demonstrates using TestNG DataProvider with a REST-assured POST request
public class Demo_04_Data_Provider {

			// DataProvider supplies test data sets to the test method
			@DataProvider(name = "data")
			public Object[][] getData() {
				Object dataSet[][] = new Object[][] {
					{ "mahambutt982@gmail.com", "Maham", "Butt", "NHS Admin" },
					{ "shameer_rules@hotmail.com", "Shameer", "Dar", "Test Engineer" }
				};
				return dataSet;
			}

			// Test method that receives data from DataProvider
			@Test(dataProvider = "data")
			public void f(String email, String firstName, String lastName, String jobTitle) {
				// Set the base URI for the API
				RestAssured.baseURI = "https://dotesthere.com/api";

				// Create a request specification
				RequestSpecification req = RestAssured.given();

				// Set the request header to JSON
				req.header("Content-Type", "application/json");

				// Create a JSON object for the request body
				JSONObject jsonObjectParam = new JSONObject();

				// Add parameters to the JSON object
				jsonObjectParam.put("email", email);
				jsonObjectParam.put("first_name", firstName);
				jsonObjectParam.put("last_name", lastName);
				jsonObjectParam.put("job", jobTitle);

				// Attach the JSON body to the request
				req.body(jsonObjectParam.toString());

				// Send the POST request to /users endpoint
				Response res = req.post("/users");

				// Print the response body
				System.out.println(res.getBody().asPrettyString());

				// Get the status code from the response
				int statusCode = res.getStatusCode();

				// Assert that the status code is 201 (Created)
				Assert.assertEquals(statusCode, 201);
			}
}
