package api.testcases;

import java.util.ArrayList;
import java.util.List;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;

import api.endpoint.PetsEndpoint;
import api.payload.Category;
import api.payload.PetsPayload;
import api.payload.Tag;
import io.restassured.response.Response;

public class PetTestCases {
	PetsPayload petpayload;
	Faker faker;
	
	@BeforeClass
	public void generetePetTestdata() {
		petpayload = new PetsPayload();
		Category category = new Category();
		faker = new Faker();
		category.setId(faker.idNumber().hashCode());
		category.setName(faker.name().name());
		petpayload.setId(faker.idNumber().hashCode()); // id use
	    petpayload.setCategory(category);
	    petpayload.setName(faker.name().name());
	    List<String> photoUrls = new ArrayList<>();
	    photoUrls.add(faker.internet().url());
	    petpayload.setPhotoUrls(photoUrls);
	    List<Tag> tags = new ArrayList<>();
        Tag tag = new Tag();
        tag.setId(faker.number().numberBetween(1, 50));
        tag.setName(faker.lorem().word());
        tags.add(tag);
        petpayload.setTags(tags);
        petpayload.setStatus("available");
	    
		
	}
	@Test(priority=1)
	public void  TestcreatePet() {
		
	Response response = PetsEndpoint.createpet(petpayload);
	 response.then().log().all();
	 System.out.println("----data created------");
	 Assert.assertEquals(response.statusCode(), 200);
	}
	
	@Test(priority=2)
	public void TestgetPet(){
		Response response = PetsEndpoint.getpet(this.petpayload.getId());
		response.then().log().all();
		System.out.println("-------------data getting------------");
		Assert.assertEquals(response.statusCode(), 200);
		
	}
	@Test(priority=3)
	public void TestupdatePet()
	{    petpayload.setName(faker.name().name());
		Response response = PetsEndpoint.updatepet(petpayload);
		response.then().log().all();
		System.out.println("-----------------data update-------");
		Assert.assertEquals(response.statusCode(), 200);
		
		Response responsepostupdate = PetsEndpoint.updatepet(petpayload);
		responsepostupdate.then().log().all();
		System.out.println("-------------------post update-------------");
		Assert.assertEquals(responsepostupdate.statusCode(), 200);
	}
	
	@Test(priority=4)
	public void TestdeletePet() {
		Response response = PetsEndpoint.deletepet(this.petpayload.getId());
		response.then().log().all();
		System.out.println("--------------------data delete-----------------");
		Assert.assertEquals(response.statusCode(), 200);
		
		
	}
	

}
