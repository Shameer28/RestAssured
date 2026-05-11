package O1_GET_API;

// This class demonstrates how to read test data from an Excel sheet and use it in API requests

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class Demo_08_Param_Excel_Sheet {
	@Test
	public void f() throws IOException {
		// Declare response variable
		Response res;

		// Path to the Excel file containing test data
		String path = "C:\\Users\\shame\\OneDrive\\Documents\\com.restassured\\src\\test\\resources\\IVSIS_Cred_26May17_1802.xlsx";

		// Open the Excel file
		FileInputStream fis = new FileInputStream(path);

		// Load the workbook from the file
		XSSFWorkbook workbook = new XSSFWorkbook(fis);

		// Get the sheet named 'get_param'
		XSSFSheet sheet = workbook.getSheet("get_param");

		// Use last row number for iteration
		int lastRowNum = sheet.getLastRowNum();
		System.out.println("Last row index: " + lastRowNum);

		// Loop through each row in the sheet (starting from row 1, skipping header)
		for (int i = 1; i <= lastRowNum; i++) {
			if (sheet.getRow(i) == null) {
				continue; // skip blank rows
			}
			if (sheet.getRow(i).getCell(0) == null) {
				continue; // skip rows with no cell in column 0
			}
			// Read the ID from the Excel row
			int id = (int) sheet.getRow(i).getCell(0).getNumericCellValue();

			// Send a GET request for the given ID
			res = RestAssured.get("https://dotesthere.com/api/users/" + id);

			// Print the response body
			String resBody = res.getBody().asPrettyString();
			System.out.println("Response Body is => " + resBody);
		}
		// Close the workbook and file input stream
		workbook.close();
		fis.close();
	}
}