package API_FINAL_MOCK;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;

public class Shoppersstack 
{
	@Test
    public void Create_Shopper()
    {

				RestAssured.given().relaxedHTTPSValidation().body("{\r\n"
				+ "  \"city\": \"Bangalore\",\r\n"
				+ "  \"country\": \"India\",\r\n"
				+ "  \"email\": \"sanjay4@gmail.com\",\r\n"
				+ "  \"firstName\": \"Sanjay3\",\r\n"
				+ "  \"gender\": \"MALE\",\r\n"
				+ "  \"lastName\": \"Tripathi\",\r\n"
				+ "  \"password\": \"Sanjay4@123\",\r\n"
				+ "  \"phone\": 9861345789,\r\n"
				+ "  \"state\": \"Karnataka\",\r\n"
				+ "  \"zoneId\": \"ALPHA\"\r\n"
				+ "}").contentType("application/json").when().post("https://www.shoppersstack.com/shopping/shoppers").then().statusCode(201).log().all();

    
    }
	@Test
    public void Login_shopper()
    {
		RestAssured.given().relaxedHTTPSValidation().body("{\r\n"
				+ "  \"email\": \"sanjay4@gmail.com\",\r\n"
				+ "  \"password\": \"Sanjay4@123\",\r\n"
				+ "  \"role\": \"SHOPPER\"\r\n"
				+ "}").contentType("application/json").when().post("https://www.shoppersstack.com/shopping/users/login").then().statusCode(200).log().all();
    }
	@Test
    public void Create_Admin()
    {
		RestAssured.given().relaxedHTTPSValidation().body("{\r\n"
				+ "  \"city\": \"Bangalore\",\r\n"
				+ "  \"country\": \"India\",\r\n"
				+ "  \"email\": \"prakash3@gmail.com\",\r\n"
				+ "  \"firstName\": \"Prakash\",\r\n"
				+ "  \"gender\": \"MALE\",\r\n"
				+ "  \"imageId\": \"string\",\r\n"
				+ "  \"jwtToken\": \"string\",\r\n"
				+ "  \"lastName\": \"Dash\",\r\n"
				+ "  \"password\": \"Prakash3@123\",\r\n"
				+ "  \"phone\": \"9861098765\",\r\n"
				+ "  \"role\": \"ADMIN\",\r\n"
				+ "  \"state\": \"Karnataka\",\r\n"
				+ "  \"status\": \"ACTIVE\",\r\n"
				+ "  \"token\": \"string\",\r\n"
				+ "  \"zoneId\": \"string\"\r\n"
				+ "}").contentType("application/json").when().post("https://www.shoppersstack.com/shopping/admin").then().statusCode(201).extract().response();
        
    }
	@Test
    public void Login_Admin()
    {
		RestAssured.given().relaxedHTTPSValidation().body("{\r\n"
				+ "  \"email\": \"prakash3@gmail.com\",\r\n"
				+ "  \"password\": \"Prakash3@123\",\r\n"
				+ "  \"role\": \"ADMIN\"\r\n"
				+ "}").contentType("application/json").when().post("https://www.shoppersstack.com/shopping/users/login").then().statusCode(200).log().all();

    }

}
