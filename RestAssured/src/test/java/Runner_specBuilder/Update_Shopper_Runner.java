package Runner_specBuilder;

import org.testng.annotations.Test;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import Pojo_using_SpecBuilder.shpr_profile;
import SpecBuilder.body_spec_builder;
import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

public class Update_Shopper_Runner 
{
	@Test
	public void Update() throws JsonProcessingException
	{
		String token ="eyJhbGciOiJIUzI1NiJ9.eyJzdWIiOiJCTGF0dWtAZ21haWwuY29tIFNIT1BQRVIiLCJleHAiOjE3NDc3OTMzOTMsImlhdCI6MTc0Nzc1NzM5M30.Rft_nMjwq7q56BfIQkEzv4qhnEOSiomJDJhTXlnmKzs";
        int id = 250303;
		
		shpr_profile sp=new shpr_profile();
		sp.setCity("Ahmednagar");
		sp.setCountry("India");
		sp.setEmail("edcba@gmail.com");
		sp.setFirstName("Sagarjun");
		sp.setGender("MALE");
		sp.setLastName("Kar");
		sp.setPassword("qwerty@234");
		sp.setPhone("9861098765");
		sp.setState("Maharashtra");
		sp.setZoneId("ALPHA");
		
		ObjectMapper obj=new ObjectMapper();
		String body = obj.writerWithDefaultPrettyPrinter().writeValueAsString(sp);
		
		//System.out.println(body);
		
		body_spec_builder bs=new body_spec_builder();
		RequestSpecification req = bs.Request(body,"https://www.shoppersstack.com/shopping","application/json");
		ResponseSpecification res = bs.Response(200, "HTTP/1.1 200 ", "message", "Success", 5000l);
		
		RestAssured.given().relaxedHTTPSValidation().spec(req).pathParam("shopperId", id).auth().oauth2(token).
		when().patch("/shoppers/{shopperId}").
		then().spec(res).log().all();
		
		
	}

}
