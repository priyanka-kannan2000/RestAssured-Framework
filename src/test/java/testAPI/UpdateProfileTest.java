package testAPI;

import org.testng.annotations.Test;

import base.AuthorizationService;
import base.UserMangementService;
import io.restassured.response.Response;
import requestmodel.LoginRequestPojo;
import requestmodel.UpdateProfileRequestPojo;
import responsemodel.LoginResponsePojo;

public class UpdateProfileTest {
	
	@Test
	public void updateProfile() {
		AuthorizationService auth= new AuthorizationService();
	    LoginRequestPojo loginrequest = new LoginRequestPojo("Parvathy","Parvathy@2000");
		Response res = auth.login(loginrequest);
		LoginResponsePojo response =res.as(LoginResponsePojo.class);
		
		UserMangementService u = new UserMangementService();
		UpdateProfileRequestPojo pojo = new UpdateProfileRequestPojo.Builder().firstName("Parvathy").lastName("Arun")
				.email("parvathy@gmail.com").mobileNumber("3290202901").build();
		Response r=u.updateProfile(pojo, response.getToken());
		System.out.println(r.asPrettyString());
	}
}
