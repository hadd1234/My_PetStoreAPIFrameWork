package api.endpoints;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import api.payloads.User;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class UserEndPoints 
{
	public static Response createUser(User payload)
	{
		Response reponse=given()
			.contentType(ContentType.JSON)
			.accept(ContentType.JSON)
			.body(payload)
		.when()
			.post(Routes.userPost_url);
	
		return reponse;		
	}
	
	public static Response getUser(String username) 
	{
		Response response=given()
			.accept(ContentType.JSON)
			.pathParam("username", username)
		.when()
			.get(Routes.userGet_url);
		
		return response;
	}
	
	public static Response updateUser(String username,User payload) 
	{
		Response response=given()
			.contentType(ContentType.JSON)
			.accept(ContentType.JSON)
			.pathParam("username",username)
			.body(payload)
		.when()
			.put(Routes.userPut_url)
		;
		return response;
	}
	
	public static Response deleteUser(String username) 
	{
		Response response=given()
			.contentType(ContentType.JSON)
			.pathParam("username", username)
		.when()
			.delete(Routes.userDelete_url);
		return response;
	}
}
