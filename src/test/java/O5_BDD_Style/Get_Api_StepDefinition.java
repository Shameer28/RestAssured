package O5_BDD_Style;

import org.testng.Assert;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class Get_Api_StepDefinition {

	Response res;
	RequestSpecification reqSpec;

	@Given("A list of details are available")
	public void a_list_of_details_are_available() {
		// Write code here that turns the phrase above into concrete actions
		RestAssured.baseURI = "https://api.restful-api.dev";
		reqSpec = RestAssured.given();

	}

	@When("user sends the GET request")
	public void user_sends_the_get_request() {
		// Write code here that turns the phrase above into concrete actions
		res = reqSpec.get("/objects");
	}

	@Then("data should be retrieved")
	public void data_should_be_retrieved() {
		// Write code here that turns the phrase above into concrete actions
		System.out.println(res.getBody().asPrettyString());

	}

	@Then("status code and status line should be validated")
	public void status_code_and_status_line_should_be_validated() {
		// Write code here that turns the phrase above into concrete actions
		int statusCode = res.getStatusCode();
		String statusLine = res.getStatusLine();
		System.out.println("Status Code: " + statusCode);
		System.out.println("Status Line: " + statusLine);

		Assert.assertEquals(statusCode, 200);
		Assert.assertEquals(statusLine, "HTTP/1.1 200 OK");

	}

}
