package api.test;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.annotations.Test;

import static org.awaitility.Awaitility.await;


import java.time.Instant;
import java.util.Date;
import java.util.concurrent.TimeUnit;

import api.endpoints.StoreEndPoints;
import api.payloads.Store;
import api.utilities.DataProviders;
import io.restassured.response.Response;

public class StoreTest_DataDriven 
{
	Logger logger;
	@Test(priority = 1, dataProvider = "StoreData", dataProviderClass = DataProviders.class)
	public void createStore_DD(String id, String petId, String quantity, String shipDate, String status, String complete) throws InterruptedException
	{
		logger = LogManager.getLogger(this.getClass());
		Store storePayload = new Store();
		storePayload.setId(Integer.parseInt(id));
		storePayload.setPetId(Integer.parseInt(petId));
		storePayload.setQuantity(Integer.parseInt(quantity));
		
		Instant instant = Instant.parse(shipDate);
		Date shipmentDate =Date.from(instant);
		storePayload.setShipDate(shipmentDate);
		
		storePayload.setStatus(status);
		storePayload.setComplete(Boolean.valueOf(complete));
		logger.info("************* Create Store Data driven Started**********");
		 await()
	        .atMost(30, TimeUnit.SECONDS)       // maximum wait time
	        .pollInterval(5, TimeUnit.SECONDS)  // how often to retry
	        .untilAsserted(() -> {		
		Response response=StoreEndPoints.createStore(storePayload);
		response.then().statusCode(200);
		response.then().log().all();
		logger.info("************* Create Store data driven ended**********");
		});
	}
	
	@Test(priority = 2, dataProvider = "StoreID", dataProviderClass = DataProviders.class)
	public void deleteStore_DD(String id) throws InterruptedException
	{
		logger.info("************* Delete Store Data driven Started**********");
		 await()
	        .atMost(30, TimeUnit.SECONDS)       // maximum wait time
	        .pollInterval(5, TimeUnit.SECONDS)  // how often to retry
	        .untilAsserted(() -> {
		Response response=StoreEndPoints.deleteStore(Integer.parseInt(id));
		response.then().statusCode(200);
		response.then().log().all();});
		logger.info("************* Delete Store Data driven Ended**********");
	}
}
