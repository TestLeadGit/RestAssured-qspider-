package Runner;

import org.hamcrest.Matchers;
import org.testng.annotations.Test;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import Merchant_Account_POJO.Address_Pojo;
import Merchant_Account_POJO.Company_Pojo;
import Merchant_Account_POJO.Merchant_Profile;
import io.restassured.RestAssured;


public class Merchant_Profile_Runner 
{
	@Test
	public void Merchant() throws JsonProcessingException
	{
		Merchant_Profile mp=new Merchant_Profile();
		mp.setCity("Bangalore");
		mp.setCommission(35);
		
		Address_Pojo ap=new Address_Pojo();
		ap.setAddressId(0);
		ap.setBuildingInfo("qsp1");
		ap.setCity("Bangalore");
		ap.setCountry("India");
		ap.setLandmark("City");
		ap.setName("raji");
		ap.setPhone("8765409321");
		ap.setPincode("560010");
		ap.setState("Karnataka");
		ap.setStreetInfo("West");
		ap.setType("HOME");
		
		Company_Pojo cp=new Company_Pojo();
		cp.setAddress(ap);
		cp.setCompanyId(0);
		cp.setEmail("abcde@gmail.com");
		cp.setGstn("abc657");
		cp.setName("Shashi");
		cp.setPhone("9861342342");
		cp.setRegisterNumber("abc123");
		cp.setWebAddress("www.test4.com");
		
		mp.setCompany(cp);
		mp.setCountry("India");
		mp.setCreatedDateTime("2025-05-19T04:33:52.449Z");
		mp.setDob("2025-05-19");
		mp.setEmail("hiibye@gmail.com");
		mp.setFirstName("Shah");
		mp.setGender("MALE");
		mp.setImageId("string");
		mp.setJwtToken("string");
		mp.setLastName("Kar");
		mp.setPassword("Saroj@123");
		mp.setPhone("9861345098");
		mp.setProductAdded(0);
		mp.setProductLimit(10);
		mp.setRole("MERCHANT");
		mp.setState("Karnataka");
		mp.setStatus("ACTIVE");
		mp.setToken("string");
		mp.setZoneId("ALPHA");
		 ObjectMapper obj=new ObjectMapper();
		    String body = obj.writerWithDefaultPrettyPrinter().writeValueAsString(mp);
		    System.out.println(body);
		    
		    
		    RestAssured.given().relaxedHTTPSValidation().
		    body(body).contentType("application/json").
		    when().post("https://www.shoppersstack.com/shopping/merchants").
		    then().statusCode(201).log().all();
		   
		
	}
	
	
}

