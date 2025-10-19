package RestfulBooker;

import org.testng.annotations.Test;

import io.restassured.RestAssured;

public class Get_Booking 
{
	@Test
	public void get()
	{
		RestAssured.given().when().get("https://restful-booker.herokuapp.com/booking/607").
		then().statusCode(200).log().all();
		
	}
}
