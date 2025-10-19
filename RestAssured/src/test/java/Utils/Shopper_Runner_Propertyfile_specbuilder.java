package Utils;

import java.io.IOException;

import org.apache.commons.lang3.RandomStringUtils;
import org.testng.annotations.Test;

import com.fasterxml.jackson.databind.ObjectMapper;

import Pojo_using_SpecBuilder.Login_Shopper;
import Pojo_using_SpecBuilder.shpr_profile;
import SpecBuilder.body_spec_builder;
import io.restassured.RestAssured;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

public class Shopper_Runner_Propertyfile_specbuilder 
{
	
	@Test
	public void Create() throws IOException
	{
		String random = RandomStringUtils.randomAlphanumeric(5);
		String email = random+"@gmail.com";
		String em = email.toLowerCase();
		Get_Property gp=new Get_Property();
		String url = gp.get("baseurl");
		String endpoint = gp.get("Shopper_profile_endpoint");
		String content_type = gp.get("content");
		String line = gp.get("status_Line_Created");
		String res_Bkey = gp.get("Bkey");
		
		shpr_profile s=new shpr_profile();
		s.setCity("Bangalore");
		s.setCountry("India");
		s.setEmail(email);
		s.setFirstName("Singham");
		s.setGender("MALE");
		s.setLastName("Dash");
		s.setPassword("abcde@345");
		s.setPhone("9861234076");
		s.setState("Karnataka");
		s.setZoneId("ALPHA");
		
		ObjectMapper obj=new ObjectMapper();
		String body = obj.writerWithDefaultPrettyPrinter().writeValueAsString(s);
		
		
		
		body_spec_builder bs=new body_spec_builder();
		RequestSpecification req = bs.Request(body,url, content_type);
		ResponseSpecification res = bs.Response(201, line, res_Bkey, "Created", 15000l);
		
		RestAssured.given().relaxedHTTPSValidation().spec(req).when().post(endpoint).then().spec(res).log().all();
	}
	
	@Test
	public void Login() throws IOException
	{
		Get_Property gp=new Get_Property();
		String eml = gp.get("email");
		String psw = gp.get("pass");
		String role = gp.get("Role_1");
		String content_type = gp.get("content");
		String line = gp.get("status_Line_OK");
		String msg = gp.get("Bkey");
		String login_Endpoint = gp.get("Users_login_endpoint");
		String url = gp.get("baseurl");
		Login_Shopper sp=new Login_Shopper();
		sp.setEmail(eml);
		sp.setPassword(psw);
		sp.setRole(role);
		
		ObjectMapper obj1=new ObjectMapper();
		String body = obj1.writerWithDefaultPrettyPrinter().writeValueAsString(sp);
		
		body_spec_builder b=new body_spec_builder();
		RequestSpecification req = b.Request(body, url, content_type);
		ResponseSpecification res = b.Response(200, line, msg, "OK", 5000l);
		
		RestAssured.given().relaxedHTTPSValidation().spec(req).when().post(login_Endpoint).then().spec(res).log().all();
	}
	
	@Test
	public void get() throws IOException
	{
		Get_Property gp=new Get_Property();
		String token = gp.get("jwtToken");
		//String id =gp.get("id");
		int idn = Integer.parseInt(gp.get("id"));
		String msg = gp.get("Bkey");
		String url=gp.get("baseurl");
		String endpoint = gp.get("Shopper_Get_Endpoint");
		String line = gp.get("status_Line_OK");
		
		body_spec_builder b=new body_spec_builder();
		ResponseSpecification res = b.Response(200, line, msg, "Success", 15000l);
		
		RestAssured.given().relaxedHTTPSValidation().auth().oauth2(token).pathParam("shopperId", idn).when().get(url+endpoint).then().spec(res).log().all();
	}

}
