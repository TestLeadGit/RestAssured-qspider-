package SpecBuilder;

import org.hamcrest.Matchers;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

public class body_spec_builder 
{
	@BeforeMethod
	public RequestSpecification Request(String body,String url,String content)
	{
		RequestSpecBuilder req=new RequestSpecBuilder();
		RequestSpecification request = req.setBody(body).setBaseUri(url).
				                       setContentType(content).build();
		return request;
	}
	
	@AfterMethod
	public ResponseSpecification Response(int code,String line,String Bkey,String Bvalue,long res_time)
	{
		ResponseSpecBuilder res=new ResponseSpecBuilder();
		ResponseSpecification response = res.expectStatusCode(code).expectStatusLine(line).expectBody(Bkey,Matchers.equalTo(Bvalue)).expectResponseTime(Matchers.lessThanOrEqualTo(res_time)).build();
		return response;
	  
	
	}

}
