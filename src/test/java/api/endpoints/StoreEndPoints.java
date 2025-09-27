package api.endpoints;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import api.payloads.Store;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class StoreEndPoints
{
	public static Response createStore(Store payload) 
	{
		Response response=given()
			.contentType(ContentType.JSON)
			.accept(ContentType.JSON)
			.body(payload)
		.when()
			.post(Routes.storePost_url);
		return response;
	}
	
	public static Response getStore(int orderno) 
	{
		Response response=given()
				.accept(ContentType.JSON)
				.pathParam("orderId", orderno)
		.when()
			.get(Routes.storeGet_url);
		return response;
	}
	
	public static Response deleteStore(int orderno) 
	{
		Response response=given()
			.accept(ContentType.JSON)
			.pathParam("orderId", orderno)
		.when()
			.delete(Routes.storeDelete_url);
		return response;
	}

}
