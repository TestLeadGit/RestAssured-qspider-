package Runner_specBuilder;

import org.testng.annotations.Test;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import Pojo_using_SpecBuilder.Login_Shopper;
import Pojo_using_SpecBuilder.shpr_profile;
import SpecBuilder.body_spec_builder;
import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import Pojo_using_SpecBuilder.shpr_profile;

public class Login_Runner 
{
	public String token;
	@Test
	public void Login() throws JsonProcessingException
	{
		Login_Shopper ls=new Login_Shopper();
		ls.setEmail("BLatuk@gmail.com");
		ls.setPassword("abcde@123");
		ls.setRole("SHOPPER");
		
		ObjectMapper obj=new ObjectMapper();
	    String jsonbody = obj.writerWithDefaultPrettyPrinter().writeValueAsString(ls);
	    
	    System.out.println(jsonbody);
	    
	    body_spec_builder bsp=new body_spec_builder();
	    RequestSpecification req = bsp.Request(jsonbody,"https://www.shoppersstack.com/shopping" ,"application/json");
	    ResponseSpecification res = bsp.Response(200,"HTTP/1.1 200 ","message","OK", 5000l);
	    
	    RestAssured.given().relaxedHTTPSValidation().spec(req).when().post("/users/login").then().spec(res).log().all();
		
	}

}
