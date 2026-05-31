package api.endpoint;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import static io.restassured.RestAssured.given;

import api.payload.PetsPayload;
public class PetsEndpoint {
	
	//create pet
	public static Response createpet(PetsPayload payload) {
		Response response = given().accept(ContentType.JSON).contentType(ContentType.JSON)
		.body(payload)
		.when().post(Routes.pet_post_uri);
		return response;
	}
 
	//get pet
	public static Response getpet(int PetId) {
		Response response = given().accept(ContentType.JSON)
		.pathParam("petId", PetId)
		.when().get(Routes.pet_get_uri);
		return response;
	}
	public static Response updatepet(PetsPayload payload) {
		Response response = given().accept(ContentType.JSON).contentType(ContentType.JSON)
		.body(payload)
		.when().put(Routes.pet_put_uri);
		return response;
	}
	//delete pet
	public static Response deletepet(int PetId) {
		Response response = given().accept(ContentType.JSON)
		.pathParam("petId", PetId)
		.when().delete(Routes.pet_delete_uri);
		return response;
	}
}
