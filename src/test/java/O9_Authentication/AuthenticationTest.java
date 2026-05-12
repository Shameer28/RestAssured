package O9_Authentication;

import static io.restassured.RestAssured.given;
import static org.hamcrest.CoreMatchers.equalTo;

import org.testng.annotations.Test;

import io.restassured.RestAssured;

// Test class demonstrating various authentication methods using RestAssured
/*
 * How Authorization Works in APIs
When you test with Rest Assured:

You authenticate (get a token, or login with credentials).

You pass that token/credentials with each request.

The server checks your role/permissions and decides if you’re authorized.

 
 */
public class AuthenticationTest {

	// Basic HTTP Authentication: Sends credentials in the HTTP header (Base64
	// encoded)
	@Test
	public void basicAuthentication() {
		// Set the base URI for the API
		RestAssured.baseURI = "http://postman-echo.com";
		// Build and send the GET request with basic authentication, then validate the
		// response
		given().relaxedHTTPSValidation() // Accepts all SSL certificates (useful for self-signed certs)
				.auth().basic("postman", "password") // Provide username and password for basic auth
				.when().get("/basic-auth") // Send GET request to /basic-auth endpoint
				.then().statusCode(200) // Assert that status code is 200 OK
				.body("authenticated", equalTo(true)); // Assert that the response JSON has 'authenticated': true
	}

	// Preemptive Basic Authentication: Sends credentials without waiting for a
	// server challenge
	@Test
	public void preemptiveBasicAuthentication() {
		// Set the base URI for the API
		RestAssured.baseURI = "http://postman-echo.com";
		// Build and send the GET request with preemptive basic authentication, then
		// validate the response
		given().relaxedHTTPSValidation() // Accepts all SSL certificates
				.auth().preemptive().basic("postman", "password") // Preemptively send credentials
				.when().get("/basic-auth") // Send GET request
				.then().statusCode(200) // Assert status code
				.body("authenticated", equalTo(true)); // Assert response JSON
	}

	// Digest Authentication: More secure than basic, uses a challenge-response
	// handshake
	@Test
	public void digestAuthentication() {
		// Set the base URI for the API
		RestAssured.baseURI = "http://postman-echo.com";
		// Build and send the GET request with digest authentication, then validate the
		// response
		given().relaxedHTTPSValidation() // Accepts all SSL certificates
				.auth().digest("postman", "password") // Use digest authentication
				.when().get("/basic-auth") // Send GET request
				.then().statusCode(200) // Assert status code
				.body("authenticated", equalTo(true)); // Assert response JSON
	}

	// Bearer Token Authentication: Uses an OAuth2 Bearer token in the Authorization
	// header
	@Test
	public void authorization_BearerToken() {
		// Set the base URI for the API (not used in this example, as full URL is
		// provided below)
		RestAssured.baseURI = "http://postman-echo.com";
		String token = "your-access-token"; // Replace with a valid token for real tests
		// Build and send the GET request with Bearer token in the Authorization header
		given().header("Authorization", "" + token) // Set the Authorization header
				.when().get("https://api.example.com/secure/data") // Send GET request to secure endpoint
				.then().statusCode(200); // Assert status code
	}

	// OAuth 1.0 Authentication: Uses consumer key/secret and access token/secret
	// for signing requests
	@Test
	public void authorization_OAuth1() {
		// Set the base URI for the API
		RestAssured.baseURI = "http://postman-echo.com";
		// Build and send the GET request with OAuth 1.0 credentials
		given().auth().oauth("consumerKey123", "consumerSecret456", "accessToken789", "tokenSecret101112") // Provide
																											// OAuth 1.0
																											// credentials
				.when().get("") // Send GET request (endpoint should be specified)
				.then().statusCode(200) // Assert status code
				.log().all(); // Log the full response
	}

}