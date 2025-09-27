package api.test;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;

import static org.awaitility.Awaitility.await;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.logging.LogManager;

import org.apache.logging.log4j.Logger;
import org.testng.annotations.BeforeClass;
import com.github.javafaker.Faker;

import api.endpoints.PetEndPoints;
import api.payloads.Category;
import api.payloads.Pet;
import api.payloads.Tag;
import io.restassured.response.Response;

public class PetTest 
{
	Pet petPayload;
	Faker faker;
	Logger logger;
	
	@BeforeClass
	public void setUp()
	{
		petPayload= new Pet();
		logger= org.apache.logging.log4j.LogManager.getLogger(this.getClass());
		faker= new Faker();
		petPayload.setId(faker.idNumber().hashCode());
		Category categroy = new Category();
		categroy.setId(faker.number().randomDigitNotZero());
		categroy.setName(faker.name().name());
		petPayload.setCategory(categroy);
		String[] photoUrls = {faker.internet().url(), faker.internet().url()};
		petPayload.setPhotoUrls(photoUrls);
		List<Tag> tags= new ArrayList<>();
		Tag tag1=new Tag();
		tag1.setId(faker.number().randomDigitNotZero());
		tag1.setName(faker.name().name());
		tags.add(tag1);
		Tag tag2= new Tag();
		tag2.setId(faker.number().randomDigitNotZero());
		tag2.setName(faker.name().name());
		tags.add(tag2);
		petPayload.setTags(tags);
		petPayload.setStatus("Available");		
	}
	
	@Test(priority = 1)
	public void testCreatePet() throws InterruptedException
	{
		logger.info("************ Create pet started*********************");
		 await()
	        .atMost(30, TimeUnit.SECONDS)       // maximum wait time
	        .pollInterval(5, TimeUnit.SECONDS)  // how often to retry
	        .untilAsserted(() -> {
		Response response=PetEndPoints.createPet(petPayload);
		response.then().statusCode(200);
		response.then().log().all();
		});
		 logger.info("************ Create pet Completed*********************");
	}
	
	@Test(priority = 2)
	public void testGetPet() throws InterruptedException
	{
		logger.info("************ Get pet started*********************");
		 await()
	        .atMost(30, TimeUnit.SECONDS)       // maximum wait time
	        .pollInterval(5, TimeUnit.SECONDS)  // how often to retry
	        .untilAsserted(() -> {
		Response response=PetEndPoints.getPet(petPayload.getId());
		response.then().statusCode(200);
		response.then().log().all();});
		logger.info("************ Get pet Completed*********************");
	}
	
	@Test(priority = 3)
	public void testUpdatePet() throws InterruptedException
	{
		String[] photoUrls = {faker.internet().url(), faker.internet().url()};
		petPayload.setPhotoUrls(photoUrls);
		logger.info("************ Update pet started*********************");
		 await()
	        .atMost(30, TimeUnit.SECONDS)       // maximum wait time
	        .pollInterval(5, TimeUnit.SECONDS)  // how often to retry
	        .untilAsserted(() -> {
		Response response=PetEndPoints.updatePet(petPayload);
		response.then().statusCode(200);
		response.then().log().all();
		});
		logger.info("************ Update pet Completed*********************");
	}
	
	@Test(priority = 4)
	public void testDeletePet() throws InterruptedException
	{
		logger.info("************ Delete pet started*********************");
		 await()
	        .atMost(30, TimeUnit.SECONDS)       // maximum wait time
	        .pollInterval(5, TimeUnit.SECONDS)  // how often to retry
	        .untilAsserted(() -> {
		Response resposne=PetEndPoints.deletePet(petPayload.getId());
		resposne.then().statusCode(200);
		resposne.then().log().all();});
		logger.info("************ Delete pet completed*********************");
	}

}
