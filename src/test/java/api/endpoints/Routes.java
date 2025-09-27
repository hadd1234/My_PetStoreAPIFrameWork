package api.endpoints;

public class Routes 
{
	//baseURL
	public static String base_url= "https://petstore.swagger.io/v2";
	
	//User module
	public static String userPost_url=base_url+"/user";
	public static String userGet_url= base_url+"/user/{username}";
	public static String userPut_url= base_url+"/user/{username}";
	public static String userDelete_url= base_url+"/user/{username}";
	
	//Store module
	public static String storePost_url=base_url+"/store/order";
	public static String storeGet_url= base_url+"/store/order/{orderId}";
	public static String storeDelete_url= base_url+"/store/order/{orderId}";
	
	//Pet module
	public static String petPost_url=base_url+"/pet";
	public static String petGet_url= base_url+"/pet/{petId}";
	public static String petPut_url= base_url+"/pet";
	public static String petDelete_url= base_url+"/pet/{petId}";
	
	
}
