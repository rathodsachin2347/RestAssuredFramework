package api.endpoint;

import static io.restassured.RestAssured.given;

import api.payload.UserPayload;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class UserEnpoint {
	
	// create user 
	public static Response createuser(UserPayload payload) {
		 
	Response response = given().accept(ContentType.JSON).contentType(ContentType.JSON)
		.body(payload)
		.when()
		.post(Routes.user_post_uri );
	return response;
		
	}
	
	// get user 
	public static Response getuser(String UserName) {
		 
	Response response = given().accept(ContentType.JSON)
		.pathParam("username",UserName)
		.when()
		.get(Routes.user_get_uri );
	return response;
		
	}
	//update user
	public static Response updateuser(UserPayload payload,String Username ) {
		 
		Response response = given().accept(ContentType.JSON)
			  .contentType(ContentType.JSON)
			   .pathParam("username",Username)
			   .body(payload)
			   .when()
			   .put(Routes.user_put_uri );
		return response;
			
		}
	//delete user
	public static Response deleteuser(String UserName) {
		 
		Response response = given().accept(ContentType.JSON).contentType(ContentType.JSON)
			.pathParam("username",UserName)
			.when()
			.delete(Routes.user_delete_uri );
		return response;
			
		}
	
	

}
