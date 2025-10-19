package RestAssured;

import org.testng.annotations.Test;

import io.restassured.RestAssured;


public class Reqres_Post 
{
	
		@Test
	
			public void Create()
			{
				RestAssured.given().body("{\r\n"
						+ "    \"name\": \"morpheus\",\r\n"
						+ "    \"job\": \"leader\"\r\n"
						+ "}").contentType("application/json").when().post("https://reqres.in/api/users")
				.then().statusCode(201).log().all();
			}
		
	@Test(priority = 1,dependsOnMethods = {"Create"},invocationCount = 2)	
	public void get()
	{
		RestAssured.given().when().get("https://reqres.in/api/users?page=2").then().statusCode(200).log().all();
	}
	
	@Test(priority = 2)
	public void update()
	{
		RestAssured.given().body("{\r\n"
				+ "    \"name\": \"morpheus\",\r\n"
				+ "    \"job\": \"zion resident\"\r\n"
				+ "}").contentType("application/json").when().put("https://reqres.in/api/users/2").then().statusCode(200).log().all();
	}
	

}
