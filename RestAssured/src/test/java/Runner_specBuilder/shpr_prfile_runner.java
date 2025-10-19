package Runner_specBuilder;
import org.apache.commons.lang3.RandomStringUtils;
import org.hamcrest.Matchers;
import org.testng.annotations.Test;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import Pojo.Shopper_Profile_Pojo;
import SpecBuilder.body_spec_builder;
import io.restassured.RestAssured;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

	public class shpr_prfile_runner 
	{
		public String email;
		@Test
		public void Create() throws JsonProcessingException
		{
			email = RandomStringUtils.randomAlphanumeric(6)+"@gmail.com";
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
		    
		    body_spec_builder bsp=new body_spec_builder();
		    RequestSpecification req = bsp.Request(jsonbody,"https://www.shoppersstack.com/shopping", "application/json");
		    ResponseSpecification res = bsp.Response(201,"HTTP/1.1 201 ","message","Created", 5000l);
		    
		    RestAssured.given().relaxedHTTPSValidation().spec(req).when().post("/shoppers").then().spec(res).log().all();
		    
			
		}

	}

