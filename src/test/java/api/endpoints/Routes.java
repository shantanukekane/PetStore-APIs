package api.endpoints;

/*
 *  main Url : https://petstore.swagger.io/v2
 *  User
 * create POST: https://petstore.swagger.io/v2/user
 * get user GET : https://petstore.swagger.io/v2/user/{username}
 * Update User PUT: https://petstore.swagger.io/v2/user/{username}
 * Delete User Delete : https://petstore.swagger.io/v2/user/{username}
 *  
 *  // store Module
 *  
 * post url = https://petstore.swagger.io/v2/store/order
 * get url = https://petstore.swagger.io/v2/store/inventory
 * get url = https://petstore.swagger.io/v2/store/order/{orderId}
 * delete url = https://petstore.swagger.io/v2/store/order/{orderId}
 *  
 *  
 *  // pet Module
 *  
 *  
 *  
 *  
 */


public class Routes {

	public static String base_url = "https://petstore.swagger.io/v2";
	
	// User Module
	
	public static String post_url = base_url+"/user";
	public static String get_url = base_url+"/user/{username}";
	public static String update_url = base_url+"/user/{username}";
	public static String delete_url = base_url+"/user/{username}";
	
	// store Module
	
	/* post url = https://petstore.swagger.io/v2/store/order
	 * get url = https://petstore.swagger.io/v2/store/inventory
	 * get url = https://petstore.swagger.io/v2/store/order/{orderId}
	 * delete url = https://petstore.swagger.io/v2/store/order/{orderId}
	 * 
	 */
	
	public static String post_store_url = base_url+"/store/order";
	public static String get_store_url = base_url+"/store/order/{id}";
    public static String update_store_url = base_url+"/store/order/{id}";
    public static String delete_store_url = base_url+"/store/order/{id}";
    public static String get_inv_url = base_url+"/store/inventory";
	
	
	
	
	// Pet Module
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
