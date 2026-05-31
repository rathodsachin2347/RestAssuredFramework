package api.endpoint;

public class Routes {
	
	// All URL Of User module for create, get,update, and delete
	
	public static String  base_uri = "https://petstore.swagger.io/v2";
	
	public static String user_post_uri = base_uri+"/user";
	
	public static String user_get_uri = base_uri+"/user/{username}";
	public static String user_put_uri = base_uri+"/user/{username}";
	public static String  user_delete_uri =base_uri+"/user/{username}";
	
	// all url of pet module
	public static String pet_post_uri = base_uri+"/pet";
	public static String pet_get_uri = base_uri+"/pet/{petId}";
	public static String pet_put_uri = base_uri+"/pet";
	public static String pet_delete_uri = base_uri+"/pet/{petId}";
	
	//all urls of Store module
	public static String store_post_uri = base_uri+"/store/order";
	public static String  store_get_uri =base_uri+"/store/order/{orderId}";
	//public static String store_put_uri = base_uri+"/order/{orderId}";
	public static String store_delete_uri = base_uri+"/store/order/{orderId}";

}
