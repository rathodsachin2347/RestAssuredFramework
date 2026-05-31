package api.endpoint;

import static io.restassured.RestAssured.given;

import api.payload.StorePayload;
import api.payload.UserPayload;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class StoreEndpoint {
	

	
		
		// create user 
		public static Response createstore(StorePayload payload) {
			 
		Response response = given().accept(ContentType.JSON).contentType(ContentType.JSON)
			.body(payload)
			.when()
			.post(Routes.store_post_uri );
		return response;
			
		}
		
		// get user 
		public static Response getstore(int OrderId) {
			 
		Response response = given().accept(ContentType.JSON)
			.pathParam("orderId",OrderId)
			.when()
			.get(Routes.store_get_uri );
		return response;
			
		}
		//update user
//		public static Response updatestore(UserPayload payload,int OrderId) {
//			 
//			Response response = given().accept(ContentType.JSON)
//				  .contentType(ContentType.JSON)
//				   .pathParam("orderId", OrderId)
//				   .body(payload)
//				   .when()
//				   .post(Routes.store_put_uri );
//			return response;
//				
//			}
		//delete user
		public static Response deletestore(int OrderId) {
			 
			Response response = given().accept(ContentType.JSON).contentType(ContentType.JSON)
				.pathParam("orderId", OrderId)
				.when()
				.delete(Routes.store_delete_uri );
			return response;
				
			}
		
		

	}



