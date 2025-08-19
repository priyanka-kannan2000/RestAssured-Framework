package base;

import io.restassured.response.Response;
import requestmodel.LoginRequestPojo;
import requestmodel.SignUpRequestPojo;

public class AuthorizationService extends BaseAPITest{
	
	public String BASE_PATH = "/api/auth/";
	
	public Response login(LoginRequestPojo loginPojo) {
		return postRequest(loginPojo, BASE_PATH+"login");
	}
	public Response signup(SignUpRequestPojo signupPojo) {
		return postRequest(signupPojo,BASE_PATH+"signup");
	}
	public void forgotPassWord() {
		
	}
	
	public void resetPassword() {
		
	}
	
	
}
