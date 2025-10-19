package Shoppersstack;

import org.apache.commons.lang3.RandomStringUtils;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;

public class Shopper_Profile 
{
	public int id;
	public String Email_Id;
	public String token;
	public String Url;
	//Register_Shopper
	@Test
	public void Register() throws InterruptedException
	{
		String random = RandomStringUtils.randomAlphanumeric(7);
		String email1 = random+"@gmail.com";
		String email = email1.toLowerCase();
		Response res = RestAssured.given().relaxedHTTPSValidation().body("{\r\n"
				+ "  \"city\": \"Bangalore\",\r\n"
				+ "  \"country\": \"India\",\r\n"
				+ "  \"email\": \""+email+"\",\r\n"
				+ "  \"firstName\": \"Banshi\",\r\n"
				+ "  \"gender\": \"MALE\",\r\n"
				+ "  \"lastName\": \"Dash\",\r\n"
				+ "  \"password\": \"Banshi@123\",\r\n"
				+ "  \"phone\": 9876543210,\r\n"
				+ "  \"state\": \"Karnataka\",\r\n"
				+ "  \"zoneId\": \"ALPHA\"\r\n"
				+ "}").contentType("application/json").
		when().post("https://www.shoppersstack.com/shopping/shoppers").
		then().statusCode(201).extract().response();
		String body = res.asPrettyString();
		System.out.println(body);
		JsonPath jp=new JsonPath(body);
		id=jp.getInt("data.userId");
		System.out.println(id);
		Email_Id=jp.get("data.email");
		System.out.println(Email_Id);
		Thread.sleep(3000);
				
		
	}
	@Test(priority = 1,dependsOnMethods = "Register")
	public void Login()
	{
		System.out.println(Email_Id);
		Response res = RestAssured.given().relaxedHTTPSValidation().body("{\r\n"
				+ "  \"email\": \""+Email_Id+"\",\r\n"
				+ "  \"password\": \"Banshi@123\",\r\n"
				+ "  \"role\": \"SHOPPER\"\r\n"
				+ "}").contentType("application/json").when().post("https://www.shoppersstack.com/shopping/users/login").then().statusCode(200).extract().response();
		String body = res.asPrettyString();
		System.out.println(body);
		JsonPath jp=new JsonPath(body);
		token=jp.getString("data.jwtToken");
		System.out.println("----END---");
	 }
	@Test(priority = 2)//dependsOnMethods = "Register")
	public void Update()
	{
		System.out.println("Update");
		String em = RandomStringUtils.randomAlphanumeric(7)+"@gmail.com";
		RestAssured.given().relaxedHTTPSValidation().body("{\r\n"
				+ "  \"city\": \"Bangalore\",\r\n"
				+ "  \"country\": \"India\",\r\n"
				+ "  \"email\": \""+em+"\",\r\n"
				+ "  \"firstName\": \"Dhoni\",\r\n"
				+ "  \"gender\": \"MALE\",\r\n"
				+ "  \"lastName\": \"Singh\",\r\n"
				+ "  \"password\": \"Dhoni@123\",\r\n"
				+ "  \"phone\": 9876123678,\r\n"
				+ "  \"state\": \"Karnataka\",\r\n"
				+ "  \"zoneId\": \"ALPHA\"\r\n"
				+ "}").auth().oauth2(token).pathParam("shopperId", id).contentType("application/json").
		when().patch("https://www.shoppersstack.com/shopping/shoppers/{shopperId}").then().statusCode(200).log().all();
	}
	@Test(priority = 3)//dependsOnMethods = "Update")
	public void Get()
	{
		RestAssured.given().relaxedHTTPSValidation().auth().oauth2(token).pathParam("shopperId",id).when().get("https://www.shoppersstack.com/shopping/shoppers/{shopperId}").then().statusCode(200).log().all();
	}
	@Test(priority = 4)//dependsOnMethods = "Register")
	public void Forgot()
	{
		Response res = RestAssured.given().relaxedHTTPSValidation().headers("email", Email_Id, "role","SHOPPER").when().post("https://www.shoppersstack.com/shopping/users/forgot-password").then().statusCode(200).extract().response();
	    String body = res.asPrettyString();
	    System.out.println(body);
	    JsonPath jp=new JsonPath(body);
	    Url=jp.getString("data.token");
	}
	@Test(priority = 5)//dependsOnMethods = "Forgot")
	public void Reset()
	{
		RestAssured.given().relaxedHTTPSValidation().header("password","123456@sar").queryParam("token",Url).when().post("https://www.shoppersstack.com/shopping/users/verify-account").then().statusCode(200).log().all();
	}
	

}
