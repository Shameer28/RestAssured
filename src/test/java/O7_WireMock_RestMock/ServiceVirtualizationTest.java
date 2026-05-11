package O7_WireMock_RestMock;

import static com.github.tomakehurst.wiremock.client.WireMock.aResponse;
import static com.github.tomakehurst.wiremock.client.WireMock.get;
import static com.github.tomakehurst.wiremock.client.WireMock.urlPathEqualTo;
import static io.restassured.RestAssured.given;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.github.tomakehurst.wiremock.WireMockServer;

import io.restassured.RestAssured;
import io.restassured.response.Response;

// Test class for demonstrating service virtualization using WireMock and RestAssured
// Mocks a REST API endpoint and verifies the response
public class ServiceVirtualizationTest {

	// WireMock server instance for mocking HTTP endpoints
	private WireMockServer wireMockServer;

	// Start WireMock server and set up mock endpoint before each test
	@BeforeEach
	public void setUp() {
		wireMockServer = new WireMockServer(9090);
		wireMockServer.start();
		System.out.println("WireMockServer started at: http://localhost:9090");
		// Stub the /objects endpoint to return a fixed JSON response
		wireMockServer.stubFor(get(urlPathEqualTo("/objects"))
				.willReturn(aResponse().withStatus(200).withHeader("Content-Type", "application/json").withBody(
						"{\"id\":\"ff8081819d82fab6019e16ac3d5d2279\",\"name\":\"Levono i5 Tower\",\"createdAt\":1778496847197,\"data\":{\"year\":2026,\"price\":2590.67,\"cpuModel\":\"Intel Core i9\",\"hardDiskSize\":\"2 TB\",\"color\":\"Black\",\"capacity\":\"512 GB\"}}")));
		System.out.println("Mock API is ready.\n");
	}

	// Test the mocked API endpoint using RestAssured
	@Test
	public void testMockApi() {

		// Set RestAssured base URI to the WireMock server
		RestAssured.baseURI = "http://localhost:9090";

		// Send GET request to /objects with a query parameter and extract the response
		Response res = given().queryParam("id", "ff8081819d82fab6019e1674f296223f").when().get("/objects").then()
				.extract().response();

		// Print status code and response body
		System.out.println("Response from Mock API: ");
		System.out.println("Status Code: " + res.getStatusCode());
		System.out.println("Respone Body: " + res.getBody().asPrettyString() + "\n");

	}

	// Stop WireMock server after each test
	@AfterEach
	public void tearDown() {
		if (wireMockServer != null && wireMockServer.isRunning()) {
			wireMockServer.stop();
			System.out.println("WireMockServer stopped.");
		}
	}
}
