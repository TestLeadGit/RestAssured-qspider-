package Utils;

import java.io.IOException;

import org.testng.annotations.Test;

import io.restassured.RestAssured;

public class Shopper_Runner 
{
	@Test
	public void Create() throws IOException
	{
		
		Get_Property gp=new Get_Property();
		String url = gp.get("baseurl");
		String endpoint = gp.get("Shopper_profile_endpoint");
		String content = gp.get("content");
		
		RestAssured.given().relaxedHTTPSValidation().body("{\r\n"
				+ "  \"city\": \"Bangalore\",\r\n"
				+ "  \"country\": \"India\",\r\n"
				+ "  \"email\": \"saroj9887@gmail.com\",\r\n"
				+ "  \"firstName\": \"Banshi\",\r\n"
				+ "  \"gender\": \"MALE\",\r\n"
				+ "  \"lastName\": \"Dash\",\r\n"
				+ "  \"password\": \"Banshi@123\",\r\n"
				+ "  \"phone\": 9876543210,\r\n"
				+ "  \"state\": \"Karnataka\",\r\n"
				+ "  \"zoneId\": \"ALPHA\"\r\n"
				+ "}").contentType(content).
		when().post(url+endpoint).
		then().statusCode(201).log().all();
	}

}
