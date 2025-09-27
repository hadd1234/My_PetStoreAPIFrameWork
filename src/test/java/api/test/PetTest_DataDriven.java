package api.test;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.annotations.Test;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;


import org.testng.annotations.Test;

import com.github.javafaker.Faker;

import api.endpoints.PetEndPoints;
import api.payloads.Category;
import api.payloads.Pet;
import api.payloads.Tag;
import api.utilities.DataProviders;
import io.restassured.response.Response;
import static org.awaitility.Awaitility.await;
public class PetTest_DataDriven 
{
	Logger logger;
	@Test(priority = 1, dataProvider = "PetData", dataProviderClass = DataProviders.class)
	public void createPet_DD(String Id, String Category_ID, String Category_Name, String Name, String PhotoUrl_1, String PhotoUrl_2, 
							 String tags_id, String tags_name,String Status) throws InterruptedException
	{
		Pet petPayload= new Pet();
		logger= LogManager.getLogger(this.getClass());
		
		petPayload.setId(Integer.parseInt(Id));
		Category categroy = new Category();
		categroy.setId(Integer.parseInt(Category_ID));
		categroy.setName(Category_Name);
		petPayload.setCategory(categroy);
		petPayload.setName(Name);
		String[] photoUrls = {PhotoUrl_1, PhotoUrl_2};
		petPayload.setPhotoUrls(photoUrls);
		List<Tag> tags= new ArrayList<>();
		Tag tag1=new Tag();
		tag1.setId(Integer.parseInt(tags_id));
		tag1.setName(tags_name);
		tags.add(tag1);
		petPayload.setTags(tags);
		petPayload.setStatus(Status);
		
		logger.info("************ Create Pet Using Data Driven*******************");
		 await()
	        .atMost(30, TimeUnit.SECONDS)       // maximum wait time
	        .pollInterval(5, TimeUnit.SECONDS)  // how often to retry
	        .untilAsserted(() -> {
		Response response=PetEndPoints.createPet(petPayload);
		response.then().statusCode(200);
		response.then().log().all();
		});
		logger.info("************ Create Pet Using Data Driven Completed*******************");
	}
	
	@Test(priority = 2, dataProvider = "PetID", dataProviderClass = DataProviders.class)
	public void deletePet_DD(String Id) throws InterruptedException 
	{
		logger.info("************ Delete Pet Using Data Driven*******************");
		 await()
	        .atMost(30, TimeUnit.SECONDS)       // maximum wait time
	        .pollInterval(5, TimeUnit.SECONDS)  // how often to retry
	        .untilAsserted(() -> {
		Response resposne=PetEndPoints.deletePet(Integer.parseInt(Id));
		resposne.then().statusCode(200);
		resposne.then().log().all();});
		logger.info("************ Delete Pet Using Data Driven*******************");
	}
}
