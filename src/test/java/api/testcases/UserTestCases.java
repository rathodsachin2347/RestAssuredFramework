package api.testcases;

import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.LogManager;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;

import io.restassured.response.Response;

import api.endpoint.UserEnpoint;
import api.payload.UserPayload;
import io.restassured.response.Response;

public class UserTestCases {
	Faker faker;
	UserPayload userpayload;
	public static Logger logger;
	@BeforeClass
	public void GenerateTestData() {
		
		faker = new Faker();
		userpayload = new UserPayload();
		
		userpayload.setId(faker.idNumber().hashCode());
		//userpayload.setUsername(faker.name().username());
		userpayload.setUsername(faker.name().firstName() .toLowerCase() + faker.number().numberBetween(1, 999));
		userpayload.setFirstName(faker.name().firstName());
		userpayload.setLastName(faker.name().lastName());
		userpayload.setEmail(faker.internet().safeEmailAddress());  
		userpayload.setPassword(faker.internet().password());       
		userpayload.setPhone(faker.phoneNumber().phoneNumber());
		userpayload.setUserStatus(faker.number().numberBetween(0, 2));
		
		 logger = LogManager.getLogger("RestAssuredAutomationFramework_test");
		
		
	}
	@Test(priority = 1)
	public void testcreateuser() {
		
		Response response = UserEnpoint.createuser(userpayload);
		response.then().log().all();
		System.out.print("-----create user data-------");
		Assert.assertEquals(response.getStatusCode(), 200);
		
		//log
		logger.info("Create User executed.");	
		
	}
   
	@Test(priority = 2)
	public void testgetuser() {
		 
		Response response = UserEnpoint.getuser(this.userpayload.getUsername());
		response.then().log().all();
		
		Assert.assertEquals(response.getStatusCode(), 200);
		logger.info("Get User Data executed.");
		
	}
	@Test(priority = 3)
	public void testupdateuser() {
		
		userpayload.setFirstName(faker.name().firstName());
		Response response = UserEnpoint.updateuser(userpayload,this.userpayload.getUsername());
		response.then().log().all();
		
		Assert.assertEquals(response.getStatusCode(), 200);
		Response responsepostupdate = UserEnpoint.updateuser(userpayload, this.userpayload.getUsername());
		responsepostupdate.then().log().all();
		Assert.assertEquals(responsepostupdate.getStatusCode(), 200);
		logger.info("Update User executed.");
		
	}
	
	@Test(priority = 4)
	public void testdeleteuser() {
		
		Response response = UserEnpoint.deleteuser(this.userpayload.getUsername());
		response.then().log().all();
		
		Assert.assertEquals(response.getStatusCode(), 200);
		logger.info("Delete User executed.");
		
	}
}
