package base;

import io.restassured.response.Response;
import requestmodel.UpdateProfileRequestPojo;

public class UserMangementService extends BaseAPITest {
	public static final String BASE_PATH = "/api/users";
	
	public Response getProfile(String token) {
		setAuthorizationToken(token);
		return getRequest(BASE_PATH+"/profile");
	}
	
	public Response updateProfile(UpdateProfileRequestPojo updatePojo,String token) {
		setAuthorizationToken(token);
		return putRequest(updatePojo,BASE_PATH+"/profile");
	}
}
