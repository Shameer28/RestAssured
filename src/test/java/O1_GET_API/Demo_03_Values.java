package O1_GET_API;

// This class demonstrates how to retrieve and print specific header values from a response using RestAssured

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class Demo_03_Values {
	@Test
	public void f() {
		// Send a GET request to the API endpoint
		Response res = RestAssured.get("https://dotesthere.com/api/users");
		// Print the response body in a pretty format
		res.getBody().prettyPrint();

		// Retrieve and print specific header values
		String contentType = res.header("Content-Type");
		System.out.println("\nContent-Type Value: " + contentType);

		String serverType = res.header("Server");
		System.out.println("\nServer Value: " + serverType);

		String date = res.header("Date");
		System.out.println("\nDate Value: " + date);

		String contentEco = res.header("Content-Encoding");
		System.out.println("\nContent-Encoding Value: " + contentEco);

		String transferEnco = res.header("Transfer-Encoding");
		System.out.println("\nTransfer-Encoding Value: " + transferEnco);
	}
}
