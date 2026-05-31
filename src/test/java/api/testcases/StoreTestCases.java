package api.testcases;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;


import api.endpoint.StoreEndpoint;
import api.payload.StorePayload;
import io.restassured.response.Response;

public class StoreTestCases {
	Faker faker;
	StorePayload storepayload;
	
	@BeforeClass
	public void  generateStoreTestData() {
		faker = new Faker();
		storepayload = new StorePayload();
		storepayload.setId(faker.idNumber().hashCode());
		storepayload.setPetId(faker.number().hashCode());
		storepayload.setQuantity(faker.number().numberBetween(1, 999));

		storepayload.setShipDate(
		        java.time.OffsetDateTime.now().plusDays(faker.number().numberBetween(1, 30)).toString()
		);

		storepayload.setStatus(
		        faker.options().option("placed", "approved", "delivered")
		);
		storepayload.setComplete(faker.bool().bool());
	}
	@Test(priority = 1)
	public void testcreatestore() {
		Response response =StoreEndpoint.createstore(storepayload);
		
		response.then().log().all();
		Assert.assertEquals(response.statusCode(),200);
	}
	
	@Test(priority = 2)
	public void testgetstore() {
		Response response = StoreEndpoint.getstore(this.storepayload.getId());
		response.then().log().all();
		Assert.assertEquals(response.statusCode(),200);
		
	}
	@Test (priority = 3)
	public void testdeletestore() {
		Response response = StoreEndpoint.deletestore(this.storepayload.getId());
		response.then().log().all();
		Assert.assertEquals(response.statusCode(),200);
		
	}

}
