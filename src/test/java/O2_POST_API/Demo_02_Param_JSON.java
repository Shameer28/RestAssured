package O2_POST_API;

// This class demonstrates how to send POST requests with JSON body using data from an Excel sheet

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.json.JSONException;
import org.json.JSONObject;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class Demo_02_Param_JSON {
	@Test
	public void f() throws IOException, JSONException {
		// Declare response variable
		Response res = null;

		// Set the base URI for REST Assured
		RestAssured.baseURI = "https://dotesthere.com/api";

		// Create a request specification
		RequestSpecification req = RestAssured.given();

		// Set the request header to accept JSON
		req.header("Content-Type", "application/json");

		// Path to the Excel file containing test data
		String filePath = "C:\\Users\\shame\\OneDrive\\Documents\\Java\\com.restassured\\src\\test\\resources\\Data_Param.xlsx";

		// Open the Excel file
		FileInputStream fis = new FileInputStream(filePath);

		// Load the workbook from the file
		XSSFWorkbook wb = new XSSFWorkbook(fis);

		// Get the sheet named 'post_param'
		XSSFSheet sheet = wb.getSheet("post_param");

		// Get the last row number to determine how many records to process
		int lastRowNum = sheet.getLastRowNum();
		System.out.println("Last row index: " + lastRowNum);

		// Loop through each row in the sheet (starting from row 1, skipping header)
		for (int i = 1; i <= lastRowNum; i++) {
			// Create a new JSON object for each row
			JSONObject reqParams = new JSONObject();
			// Read first name, last name, and email from the Excel row
			reqParams.put("first_name", sheet.getRow(i).getCell(0).getStringCellValue());
			reqParams.put("last_name", sheet.getRow(i).getCell(1).getStringCellValue());
			reqParams.put("email", sheet.getRow(i).getCell(2).getStringCellValue());

			// Set the request body to the JSON string
			req.body(reqParams.toString());

			// Send the POST request to /users endpoint
			res = req.post("/users");

			// Get the status code from the response
			int statusCode = res.getStatusCode();
			// Print the response body
			System.out.println(res.body().asPrettyString());
			// Assert that the status code is 201 (Created)
			Assert.assertEquals(statusCode, 201);
		}

		// Close the workbook and file input stream
		wb.close();
		fis.close();
	}
}
