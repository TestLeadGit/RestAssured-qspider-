package Runner;

import org.apache.commons.lang3.RandomStringUtils;
import org.hamcrest.Matchers;
import org.testng.annotations.Test;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import Pojo.Shopper_Profile_Pojo;
import io.restassured.RestAssured;

public class Shopper_Profile_Runner 
{
	
	@Test
	public void Create() throws JsonProcessingException
	{
		String email = RandomStringUtils.randomAlphanumeric(6)+"@gmail.com";
		Shopper_Profile_Pojo sp=new Shopper_Profile_Pojo();
		sp.setCity("Bangalore");
		sp.setCountry("India");
		sp.setEmail(email);
		sp.setFirstName("AdilSagar");
		sp.setGender("MALE");
		sp.setLastName("Das");
		sp.setPassword("abcde@123");
		sp.setPhone("9876123098");
		sp.setState("Karnataka");
		sp.setZoneId("ALPHA");
		
	    ObjectMapper obj=new ObjectMapper();
	    String jsonbody = obj.writerWithDefaultPrettyPrinter().writeValueAsString(sp);
	    RestAssured.given().relaxedHTTPSValidation().
	    body(jsonbody).contentType("application/json").
	    when().post("https://www.shoppersstack.com/shopping/shoppers").then().statusCode(201).and().statusLine("HTTP/1.1 201 ").and().time(Matchers.lessThanOrEqualTo(5000l)).and().
	    body("message",Matchers.equalTo("Created")).log().all();
	    
		
	}

}
