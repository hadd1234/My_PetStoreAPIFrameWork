package api.endpoints;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import api.payloads.Pet;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class PetEndPoints 
{
	public static Response createPet(Pet payload)
	{
		Response response=given()
			.contentType(ContentType.JSON)
			.accept(ContentType.JSON)
			.body(payload)
		.when()
			.post(Routes.petPost_url);
		return response;		
	}
	
	public static Response getPet(int petId)
	{
		Response response=given()
			.accept(ContentType.JSON)
			.pathParam("petId", petId)
		.when()
			.get(Routes.petGet_url);
		return response;
	}
	
	public static Response updatePet(Pet payload)
	{
		Response response=given()
			.contentType(ContentType.JSON)
			.accept(ContentType.JSON)
			.body(payload)
		.when()
			.put(Routes.petPut_url);
		return response;
	}
	
	public static Response deletePet(int petId)
	{
		Response response=given()
			.contentType(ContentType.JSON)
			.header("api_key", "special-key")
			.pathParam("petId", petId)
		.when()
			.delete(Routes.petDelete_url);
		return response;
	}
	
}
