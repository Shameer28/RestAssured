package O8_API_Chaining;

import org.json.JSONObject;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.Method;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class APIChaining {
	@Test
	public void f() {
		// Set the base URI for the API
		RestAssured.baseURI = "https://api.restful-api.dev";

		// Create a request specification for the POST request
		RequestSpecification postReq = RestAssured.given();
		postReq.header("Content-Type", "application/json");

		// Create the data JSON object for the request body
		JSONObject data = new JSONObject();
		data.put("year", 2025);
		data.put("price", 2025.28);
		data.put("CPU model", "Intel Core i9"); // Key as per API requirement
		data.put("Hard disk size", "2 TB");      // Key as per API requirement

		// Create the main JSON object with name and data
		JSONObject jsonObjParam = new JSONObject();
		jsonObjParam.put("name", "Dell i9 Foldable Laptop");
		jsonObjParam.put("data", data);

		// Set the request body
		postReq.body(jsonObjParam.toString());

		// Send the POST request to /objects endpoint
		Response res = postReq.request(Method.POST, "/objects");

		// Print the POST response
		System.out.println("***************POST RESPONSE*****************");
		System.out.println(res.getBody().asPrettyString());
		System.out.println(res.getStatusCode() + res.getStatusLine() + "\n");

		// Extract the 'id' from the POST response using JsonPath
		JsonPath jPath = res.jsonPath();
		String id = jPath.getString("id");

		// Use the extracted id to send a GET request to retrieve the created object
		Response getRes = RestAssured.get("https://api.restful-api.dev/objects/" + id);
		System.out.println("***************GET RESPONSE*****************");
		System.out.println(getRes.getBody().asPrettyString());
	}
}