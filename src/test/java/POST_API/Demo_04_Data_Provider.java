package POST_API;

import org.json.JSONObject;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class Demo_04_Data_Provider {

	@DataProvider(name = "data")
	public Object[][] getData() {
		Object dataSet[][] = new Object[][] { { "mahambutt982@gmail.com", "Maham", "Butt", "NHS Admin" },
				{ "shameer_rules@hotmail.com", "Shameer", "Dar", "Test Engineer" } };
		return dataSet;
	}

	@Test(dataProvider = "data")
	public void f(String email, String firstName, String lastName, String jobTitle) {
		RestAssured.baseURI = "https://dotesthere.com/api";

		RequestSpecification req = RestAssured.given();

		req.header("Content-Type", "application/json");

		JSONObject jsonObjectParam = new JSONObject();

		jsonObjectParam.put("email", email);
		jsonObjectParam.put("first_name", firstName);
		jsonObjectParam.put("last_name", lastName);
		jsonObjectParam.put("job", jobTitle);

		req.body(jsonObjectParam.toString());

		Response res = req.post("/users");

		System.out.println(res.getBody().asPrettyString());

		int statusCode = res.getStatusCode();

		Assert.assertEquals(statusCode, 201);

	}
}
