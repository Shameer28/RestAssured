package O1_GET_API;

// This class demonstrates how to send a GET request and print the XML response body using RestAssured

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class Demo_07_XML {
	@Test
	public void f() {
		// Send a GET request to the API endpoint (returns XML)
		Response res = RestAssured.get("https://learn-automation.com/api-testing-using-rest-assured-online-training/");

		// Get the response body as a pretty string (formatted)
		String resBody = res.getBody().asPrettyString();
		// Print the response body
		System.out.println("Response Body is = " + resBody);
	}
}
