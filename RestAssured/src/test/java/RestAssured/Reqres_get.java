package RestAssured;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;

public class Reqres_get 
{
	@Test
	public void Get()
	{
		Response res = RestAssured.given().when().get("https://reqres.in/api/users?page=2").then().extract().response();
		String body = res.asPrettyString();
		JsonPath jp=new JsonPath(body);
		Object pag=jp.getInt("page");
		System.out.println(pag);
		String text = jp.getString("support.text");
		System.out.println(text);
		Object em = jp.get("data[4].email");//json array
		System.out.println(em);
		
		//Note:request chaining
	}

}
