package base;

import io.restassured.RestAssured;
import static io.restassured.RestAssured.*;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import requestmodel.LoginRequestPojo;

public class BaseAPITest {
	
	public static final String BASE_URI = "http://64.227.160.186:8080";
	
	RequestSpecification requestSpecification;
	
	public BaseAPITest() {
		requestSpecification = given().baseUri(BASE_URI);
	}
	public RequestSpecification setAuthorizationToken(String token) {
		return requestSpecification.header("Authorization","Bearer "+token);
	}
	public Response postRequest(Object loginPojo, String endpoint) {
		Response response = requestSpecification.log().all().contentType(ContentType.JSON).body(loginPojo)
		.when().post(endpoint);
		return response;
	}
	
	public Response getRequest(String endpoint) {
		return requestSpecification.when().get(endpoint);
	}
	
	public Response putRequest(Object updatePojo,String endpoint) {
		return requestSpecification.log().all().contentType(ContentType.JSON).body(updatePojo)
				.when().put(endpoint);
	}
}
