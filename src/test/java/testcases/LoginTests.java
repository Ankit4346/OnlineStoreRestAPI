package testcases;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.given;
import io.restassured.http.ContentType;
import static org.hamcrest.Matchers.equalTo;
import payloads.Payload;
import pojo.Login;
import routes.Routes;
import static org.hamcrest.Matchers.notNullValue;

public class LoginTests extends BaseClass{

	
	@Test
	 void testsInvalidLogin() {
		
		Login loginPayload=Payload.loginPayload();
		
		given()
		    .contentType(ContentType.JSON)
		    .body(loginPayload)
		.when()
		    .post(Routes.AUTH_LOGIN)
		.then()
		     .log().body()
		     .statusCode(401)
		     .body(equalTo("username or password is incorrect"));		
		
	}
	
	@Test
	 void testsValidLogin() {
		
		String username=confiReader.getProperty("username");
		String password=confiReader.getProperty("password");
		Login newLogin=new Login(username,password);
		
		given()
		    .contentType(ContentType.JSON)
		    .body(newLogin)
		.when()
		    .post(Routes.AUTH_LOGIN)
		.then()
		     .log().body()
		     .statusCode(201)
		     .body("token",notNullValue());		
		
	}
	
	
	
}
