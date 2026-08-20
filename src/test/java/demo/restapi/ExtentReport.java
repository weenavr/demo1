package demo.restapi;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import org.testng.annotations.Test;

public class ExtentReport {
	
	@Test
	
	public void getUser() {
		
		//Create report location
		ExtentSparkReporter spark = new ExtentSparkReporter("test-output/ExtentReport.html");
		
		//Create ExtentReports object
		
		ExtentReports extent = new ExtentReports();
		
		//Attach reporter
	
	extent.attachReporter(spark);
	
	
	//Create test
	
	ExtentTest test=extent.createTest("GetUser API");
	
	//add the information
	
	test.info("ending GET Request");
	
	
	//execute rest assured test
	given()

	.when()
	.get("https://jsonplaceholder.typicode.com/todos/1")
	.then()
	.statusCode(200)
	.body("id",equalTo(1))
	.log().all();
	
	
	//save the report
	extent.flush();
	
			
	
}
}
