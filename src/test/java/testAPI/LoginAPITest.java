package testAPI;

import org.testng.annotations.Test;

import base.AuthorizationService;
import io.restassured.response.Response;
import requestmodel.LoginRequestPojo;
import responsemodel.LoginResponsePojo;

public class LoginAPITest {
	
	@Test
	public void loginAPITest() {
		
		AuthorizationService authService = new AuthorizationService();
		LoginRequestPojo loginPojo = new LoginRequestPojo("Parvathy","Parvathy@2000");
		Response response =authService.login(loginPojo);
		System.out.println(response.asPrettyString());
		LoginResponsePojo loginResponse =response.as(LoginResponsePojo.class);
		System.out.println(loginResponse.getToken());
	}
}
