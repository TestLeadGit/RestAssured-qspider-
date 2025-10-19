package Runner_specBuilder;

import org.testng.annotations.Test;

import com.fasterxml.jackson.databind.ObjectMapper;

import SpecBuilder.body_spec_builder;
import io.restassured.RestAssured;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

public class Get_Shopper_Runner 
{
	@Test
	public void Get()
	{
		String token="eyJhbGciOiJIUzI1NiJ9.eyJzdWIiOiJCTGF0dWtAZ21haWwuY29tIFNIT1BQRVIiLCJleHAiOjE3NDc3OTA1MTgsImlhdCI6MTc0Nzc1NDUxOH0.vUU_fiyCVHSmiI7gFpl1qLK-hpSamRF80EYbkqcnWEI";
		int id = 250303;
		body_spec_builder bps=new body_spec_builder();
		ResponseSpecification res = bps.Response(200, "HTTP/1.1 200 ", "message", "Success", 5000l);
		
		RestAssured.given().relaxedHTTPSValidation().auth().oauth2(token).pathParam("shopperId", id).when().
		get("https://www.shoppersstack.com/shopping/shoppers/{shopperId}").then().spec(res).log().all();
	}
	

	
	

}
