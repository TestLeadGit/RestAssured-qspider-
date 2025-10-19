package RestfulBooker_Runner;

import org.testng.annotations.Test;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import RestfulBooker_Pojo.Booking_Date_Pojo;
import RestfulBooker_Pojo.Create_Booking_Pojo;
import io.restassured.RestAssured;

public class Create_Booking_Runner 
{
	@Test
	public void Create() throws JsonProcessingException
	{
		Create_Booking_Pojo cbp=new Create_Booking_Pojo();
		cbp.setFirstname("Jim");
		cbp.setLastname("Brown");
		cbp.setTotalprice(111);
		Booking_Date_Pojo b=new Booking_Date_Pojo();
		b.setCheckin("2018-01-01");
		b.setCheckout("2019-01-01");
		cbp.setBookingdates(b);
		cbp.setDepositpaid(true);
		cbp.setAdditionalneeds("Breakfast");
		
		ObjectMapper obj=new ObjectMapper();
		String body = obj.writerWithDefaultPrettyPrinter().writeValueAsString(cbp);
		System.out.println(body);
		
		RestAssured.given().relaxedHTTPSValidation().body(body).contentType("application/json").
		when().post("https://restful-booker.herokuapp.com/booking").then().statusCode(200).log().all();
	}

}
