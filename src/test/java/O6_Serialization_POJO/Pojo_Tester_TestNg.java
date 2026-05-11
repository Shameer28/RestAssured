package O6_Serialization_POJO;

// TestNG test class demonstrating usage of POJO classes for API serialization and deserialization

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class Pojo_Tester_TestNg {
    // Test method to POST a new user object using POJO serialization
    @Test
    public void serialization_PostMethod() {
        // Set the base URI for REST Assured
        RestAssured.baseURI = "https://api.restful-api.dev";
        RequestSpecification req = RestAssured.given();

        // Create a Data POJO instance with device details
        Data dataParam = new Data(2026, 2590.67, "Intel Core i9", "2 TB", "Black", "512 GB");
        // Create a Users POJO instance with name and data
        Users user = new Users("Levono i5 Tower", dataParam);
        // Set content type to JSON
        req.contentType("application/json");
        // Serialize POJO to JSON in request body
        req.body(user);
        // Send POST request to create a new user object
        Response res = req.post("/objects");

        // Print the response body
        System.out.println(res.getBody().asPrettyString());
    }

    // Test method to GET and deserialize a user object from the API
    @Test
    public void de_Serialization_GetMethod() {
        // Send GET request to fetch user objects and attempt to deserialize the
        // response into a Users POJO
        // Note: The endpoint returns a list/array, so this will only work if the
        // response matches the Users structure
        Users user = RestAssured.get("https://api.restful-api.dev/objects/ff8081819d82fab6019e1674f296223f").as(Users.class);
        // Print the deserialized user's name and data (may be null if mapping fails)
        System.out.println(user.getName());
        System.out.println(user.getData().getColor());
    }

}
