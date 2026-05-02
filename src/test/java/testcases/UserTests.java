package testcases;

import static io.restassured.RestAssured.given;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.everyItem;
import static org.hamcrest.Matchers.greaterThan;
import static org.hamcrest.Matchers.is;
import static org.hamcrest.Matchers.notNullValue;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import payloads.Payload;
import pojo.User;
import routes.Routes;

public class UserTests extends BaseClass{

	@Test
	void testsGetAllUsers() {
		
		given()
		.when()
		   .get(Routes.GET_ALL_USERS)
		.then()
		    .statusCode(200)
		    .body("size()", greaterThan(0))
		    .log().body();
		
	}
	
	@Test
	void testsGetUserById() {
		
		given()
		    .pathParam("id", confiReader.getIntProperty("userId"))
		.when()
		   .get(Routes.GET_USER_BY_ID)
		.then()
		    .statusCode(200)
		    .body("size()", greaterThan(0))
		    .body("id", equalTo(confiReader.getIntProperty("userId")))
		    .log().body();
		
	}
	
	@Test
		void testsGetUserWithLimit() {
			
			given()
			    .pathParam("limit", confiReader.getIntProperty("limit"))
			.when()
			   .get(Routes.GET_USERS_WITH_LIMIT)
			.then()
			    .statusCode(200)
			    .body("size()", equalTo(3))
			    .log().body();
			
		}
		
		@Test
		void testsGetUserWithSorted() {
			
			Response response=given()
			    .pathParam("order", "asc")
			.when()
			   .get(Routes.GET_USERS_SORTED)
			.then()
			    .statusCode(200)
			    .body("id", everyItem(notNullValue()))
			    .log().body()
			    .extract().response();
			
			List<Integer> UserIds=response.jsonPath().getList("id", Integer.class);
			 assertThat(isSortedAsceding(UserIds), is(true));
			
		}
		
		
		@Test
		void testsCreateUser() {
			
			User requestBody=Payload.userPayload();
			 Map<String,Object> createBody=new HashMap<>();
			 
			 createBody.put("username",requestBody.getUsername());
			 createBody.put("email",requestBody.getEmail());
			 createBody.put("password",requestBody.getPassword());
					
					given()
					    .contentType(ContentType.JSON)
					    .body(createBody)
					.when()
					   .post(Routes.CREATE_USER)
					.then()
					    .statusCode(201)
					    .log().body();		
		}
		
		
		@Test
		void testsUpdateUser() {
			
			User requestBody=Payload.userPayload();
            Map<String,Object> createBody=new HashMap<>();
			 
			 createBody.put("username",requestBody.getUsername());
			 createBody.put("email",requestBody.getEmail());
			 createBody.put("password",requestBody.getPassword());	
			
					given()
					    .pathParam("id", confiReader.getIntProperty("userId"))
					    .contentType(ContentType.JSON)
					    .body(createBody)
					.when()
					   .put(Routes.UPDATE_USER)
					.then()
					    .statusCode(200)
					    .body("username",equalTo(requestBody.getUsername()))
					    .log().body();		
		}
		
		
		@Test
		void testsDeleteUser() {
					
					given()
					    .pathParam("id", confiReader.getIntProperty("userId"))
					.when()
					   .delete(Routes.DELETE_USER)
					.then()
					    .statusCode(200);
		}
	
	
	
	
}
