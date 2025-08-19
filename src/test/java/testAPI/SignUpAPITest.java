package testAPI;

import org.testng.annotations.Test;

import base.AuthorizationService;
import io.restassured.response.Response;
import requestmodel.SignUpRequestPojo;

public class SignUpAPITest {
	
	@Test
	public void signUpAPITest() {
		AuthorizationService authService = new AuthorizationService();
		//SignUpRequestPojo signupPojo = new SignUpRequestPojo("Priyanka0709","priyanka","priyanka.k.07092000@gmail.com","Priyanka","K","7923729322");
		SignUpRequestPojo signupPojo = new SignUpRequestPojo.Builder().userName("Priyanka073208")
				.password("12342@23").mobileNumber("7988897897")
				.email("priyanka@gmail.com").firstName("Priyanka")
				.lastName("Kannan").build();
		Response resp = authService.signup(signupPojo);
		System.out.println(resp.asPrettyString());
	}
}
