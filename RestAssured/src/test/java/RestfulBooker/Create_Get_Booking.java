package RestfulBooker;

import org.testng.annotations.Test;

import groovy.transform.stc.FromString;
import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;

public class Create_Get_Booking 
{
	int id;
	String First_name;
	String Last_name;
	String token;
	@Test(priority = 1,invocationCount = 2)
	public void Create()
	{
		Response res = RestAssured.given().body("{\r\n"
				+ "    \"firstname\" : \"Virat1\",\r\n"
				+ "    \"lastname\" : \"Kohli\",\r\n"
				+ "    \"totalprice\" : 111,\r\n"
				+ "    \"depositpaid\" : true,\r\n"
				+ "    \"bookingdates\" : {\r\n"
				+ "        \"checkin\" : \"2018-01-01\",\r\n"
				+ "        \"checkout\" : \"2019-01-01\"\r\n"
				+ "    },\r\n"
				+ "    \"additionalneeds\" : \"Breakfast\"\r\n"
				+ "}").contentType("application/json").when().post("https://restful-booker.herokuapp.com/booking").then().statusCode(200)
		.extract().response();
		String body = res.asPrettyString();
		System.out.println(body);
		JsonPath jp=new JsonPath(body);
		id=jp.getInt("bookingid");
		First_name=jp.getString("booking.firstname");
		Last_name=jp.getString("booking.lastname");
		Object checkout = jp.get("booking.bookingdates.checkout");
		System.out.println(First_name);
		System.out.println(Last_name);
		System.out.println(checkout);
	}
	@Test(priority = 2, dependsOnMethods = {"Create"} )
	public void Get()
	{
		RestAssured.given().pathParam("id",id).when().get("https://restful-booker.herokuapp.com/booking/{id}").then().statusCode(200).log().all();
	}
	@Test(priority = 3)
	public void update()
	{
		RestAssured.given().auth().preemptive().basic("admin","password123").body("{\r\n"
				+ "    \"firstname\" : \"Jam\",\r\n"
				+ "    \"lastname\" : \"Brown\",\r\n"
				+ "    \"totalprice\" : 111,\r\n"
				+ "    \"depositpaid\" : true,\r\n"
				+ "    \"bookingdates\" : {\r\n"
				+ "        \"checkin\" : \"2018-01-01\",\r\n"
				+ "        \"checkout\" : \"2019-01-01\"\r\n"
				+ "    },\r\n"
				+ "    \"additionalneeds\" : \"Lunch\"\r\n"
				+ "}").contentType("application/json").pathParam("id",id).put("https://restful-booker.herokuapp.com/booking/{id}\r\n"
				+ "").then().statusCode(200).log().all();
	}
	@Test(priority = 4)
	public void Partial_Update()
	{
		RestAssured.given().auth().preemptive().basic("admin","password123").body("{\r\n"
				+ "    \"firstname\" : \"Jay\",\r\n"
				+ "    \"lastname\" : \"Brownie\"\r\n"
				+ "}").contentType("application/json").pathParam("id",id).patch("https://restful-booker.herokuapp.com/booking/{id}").then().statusCode(200).log().all();
	}
	@Test(priority = 5)
	public void delete()
	{
		RestAssured.given().auth().preemptive().basic("admin","password123").pathParam("id",id).delete("https://restful-booker.herokuapp.com/booking/{id}").then().statusCode(201).log().all();
	}
	
}
