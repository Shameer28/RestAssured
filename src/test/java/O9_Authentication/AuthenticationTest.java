package O9_Authentication;

import static io.restassured.RestAssured.given;
import static org.hamcrest.CoreMatchers.equalTo;

import org.testng.annotations.Test;

import io.restassured.RestAssured;

// Test class demonstrating different types of HTTP Basic Authentication using RestAssured
public class AuthenticationTest {
	// Standard HTTP Basic Authentication
	@Test
	public void basicAuthentication() {

		RestAssured.baseURI = "http://postman-echo.com";
		given().relaxedHTTPSValidation().auth().basic("postman", "password").when().get("/basic-auth").then()
				.statusCode(200).body("authenticated", equalTo(true));
	}

	// Preemptive Basic Authentication (credentials sent without waiting for
	// challenge)
	@Test
	public void preemptiveBasicAuthentication() {

		RestAssured.baseURI = "http://postman-echo.com";
		given().relaxedHTTPSValidation().auth().preemptive().basic("postman", "password").when().get("/basic-auth")
				.then().statusCode(200).body("authenticated", equalTo(true));

	}

}