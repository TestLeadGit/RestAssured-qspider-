package RestfulBooker;

import org.testng.annotations.Test;

import io.restassured.RestAssured;

public class Create_Authorization 
{
	@Test
	public void Create_Token()
	{
		RestAssured.given().auth().basic("admin","password123")
//		body("{\r\n"
//				+ "    \"username\" : \"admin\",\r\n"
//				+ "    \"password\" : \"password123\"\r\n"
//				+ "}").contentType("application/json").
		.when().post("https://restful-booker.herokuapp.com/auth").then().statusCode(200).log().all();
	}

}
