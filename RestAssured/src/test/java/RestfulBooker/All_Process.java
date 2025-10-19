package RestfulBooker;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;

public class All_Process 
{
	int i=0;
	int id;
	@Test
	public void Create()
	{
		i++;
		System.out.println("post"+i);
		Response res = RestAssured.given().body("{\r\n"
				+ "    \"firstname\" : \"J\",\r\n"
				+ "    \"lastname\" : \"Brown\",\r\n"
				+ "    \"totalprice\" : 111,\r\n"
				+ "    \"depositpaid\" : true,\r\n"
				+ "    \"bookingdates\" : {\r\n"
				+ "        \"checkin\" : \"2018-01-01\",\r\n"
				+ "        \"checkout\" : \"2019-01-01\"\r\n"
				+ "    },\r\n"
				+ "    \"additionalneeds\" : \"Breakfast\"\r\n"
				+ "}").contentType("application/json").when().post("https://restful-booker.herokuapp.com/booking").then().statusCode(200).extract().response();
		
		    String body = res.asPrettyString();
		    System.out.println(body);
		    JsonPath jp=new JsonPath(body);
		    id =jp.getInt("bookingid");
		    String fn = jp.getString("booking.firstname");
		    System.out.println(fn);
		    String co = jp.getString("booking.bookingdates.checkout");
		    System.out.println(co);
	}
	@Test(priority = 1,invocationCount = 3,dependsOnMethods = {"Create"} )
	public void Get()
	{
		i++;
		System.out.println("get"+i);
		RestAssured.given().pathParam("id",id).when().get("https://restful-booker.herokuapp.com/booking/{id}").then().statusCode(200).log().all();
	}
	@Test(priority = 2)
	public void Update()
	{
		i++;
		System.out.println("update"+i);
		RestAssured.given().pathParam("id", id).auth().preemptive().basic("admin", "password123").body("{\r\n"
				+ "    \"firstname\" : \"Saroj\",\r\n"
				+ "    \"lastname\" : \"Dash\",\r\n"
				+ "    \"totalprice\" : 111,\r\n"
				+ "    \"depositpaid\" : true,\r\n"
				+ "    \"bookingdates\" : {\r\n"
				+ "        \"checkin\" : \"2018-01-01\",\r\n"
				+ "        \"checkout\" : \"2019-01-01\"\r\n"
				+ "    },\r\n"
				+ "    \"additionalneeds\" : \"Breakfast\"\r\n"
				+ "}").contentType("application/json").when().put("https://restful-booker.herokuapp.com/booking/{id}").then().statusCode(200).log().all();
	}
	@Test(priority = 3)
	public void Partial_Update()
	{
		i++;
		System.out.println("partial_update"+i);
		RestAssured.given().pathParam("id", id).auth().preemptive().basic("admin", "password123").body("{\r\n"
				+ "    \"firstname\" : \"Jamesy\",\r\n"
				+ "    \"lastname\" : \"Browny\"\r\n"
				+ "}").contentType("application/json").when().patch("https://restful-booker.herokuapp.com/booking/{id}\r\n"
						+ "").then().statusCode(200).log().all();
	}
	@Test(priority = 4)
	public void Delete()
	{
		i++;
		System.out.println("delete"+i);
		RestAssured.given().pathParam("id", id).auth().preemptive().basic("admin", "password123").when().delete("https://restful-booker.herokuapp.com/booking/{id}\r\n"
				+ "").then().statusCode(201).log().all();
	}

}
