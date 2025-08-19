package testAPI;

import org.testng.annotations.Test;

import base.AuthorizationService;
import base.UserMangementService;
import io.restassured.response.Response;
import requestmodel.LoginRequestPojo;
import responsemodel.LoginResponsePojo;

public class GetProfileAPITest {
	@Test
	public void getProfile() {
		
	    AuthorizationService auth= new AuthorizationService();
	    LoginRequestPojo loginrequest = new LoginRequestPojo("Parvathy","Parvathy@2000");
		Response res = auth.login(loginrequest);
		LoginResponsePojo response =res.as(LoginResponsePojo.class);
		response.getToken();
		UserMangementService us = new UserMangementService();
		Response res1=us.getProfile(response.getToken());
		System.out.println(res1.asPrettyString());
	}
}
