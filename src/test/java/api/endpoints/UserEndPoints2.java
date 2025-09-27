package api.endpoints;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import java.util.ResourceBundle;

import api.payloads.User;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class UserEndPoints2 
{
	public static ResourceBundle getUrl()
	{
		ResourceBundle routes=ResourceBundle.getBundle("Routes");
		return routes;
	}
	
	public static Response createUser(User payload)
	{
		String postUrl = getUrl().getString("userPost_url");
		Response reponse=given()
			.contentType(ContentType.JSON)
			.accept(ContentType.JSON)
			.body(payload)
		.when()
			.post(postUrl);
	
		return reponse;		
	}
	
	public static Response getUser(String username) 
	{
		String getUrl = getUrl().getString("userGet_url");
		Response response=given()
			.accept(ContentType.JSON)
			.pathParam("username", username)
		.when()
			.get(getUrl);
		
		return response;
	}
	
	public static Response updateUser(String username,User payload) 
	{
		String putUrl = getUrl().getString("userPut_url");
		Response response=given()
			.contentType(ContentType.JSON)
			.accept(ContentType.JSON)
			.pathParam("username",username)
			.body(payload)
		.when()
			.put(putUrl)
		;
		return response;
	}
	
	public static Response deleteUser(String username) 
	{
		String deleteUrl = getUrl().getString("userDelete_url");
		Response response=given()
			.contentType(ContentType.JSON)
			.pathParam("username", username)
		.when()
			.delete(deleteUrl);
		return response;
	}
}
