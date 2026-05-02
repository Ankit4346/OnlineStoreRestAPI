package testcases;

import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import payloads.Payload;
import pojo.Product;

import static io.restassured.RestAssured.given;
import routes.Routes;
import utils.ConfigReader;

import static org.hamcrest.Matchers.*;

import java.util.List;

import static org.hamcrest.MatcherAssert.assertThat;

public class ProductTests extends BaseClass{

	
	@Test
	void testsGetAllProducts() {
		
		given()
		.when()
		   .get(Routes.GET_ALL_PRODUCTS)
		.then()
		    .statusCode(200)
		    .body("size()", greaterThan(0))
		    .log().body();
		
	}
	
	@Test
	void testsGetProductById() {
		
		given()
		    .pathParam("id", confiReader.getIntProperty("productId"))
		.when()
		   .get(Routes.GET_PRODUCT_BY_ID)
		.then()
		    .statusCode(200)
		    .body("size()", greaterThan(0))
		    .body("id", equalTo(confiReader.getIntProperty("productId")))
		    .log().body();
		
	}
	
	@Test
		void testsGetProductWithLimit() {
			
			given()
			    .pathParam("limit", confiReader.getIntProperty("limit"))
			.when()
			   .get(Routes.GET_PRODUCTS_WITH_LIMIT)
			.then()
			    .statusCode(200)
			    .body("size()", equalTo(3))
			    .log().body();
			
		}
		
		@Test
		void testsGetProductWithSorted() {
			
			Response response=given()
			    .pathParam("order", "asc")
			.when()
			   .get(Routes.GET_PRODUCTS_SORTED)
			.then()
			    .statusCode(200)
			    .body("id", everyItem(notNullValue()))
			    .log().body()
			    .extract().response();
			
			List<Integer> productIds=response.jsonPath().getList("id", Integer.class);
			 assertThat(isSortedAsceding(productIds), is(true));
			
		}
		
		@Test
		void testsGetAllCategories() {
			
			given()
			.when()
			   .get(Routes.GET_ALL_CATEGORIES)
			.then()
			    .statusCode(200)
			    .body("size()",greaterThan(0))
			    .log().body();		
		}
		
		@Test
		void testsGetProductByCategory() {
			
			given()
			    .pathParam("category", "jewelery")
			.when()
			   .get(Routes.GET_PRODUCTS_BY_CATEGORY)
			.then()
			    .statusCode(200)
			    .body("size()",greaterThan(0))
			    .body("category", everyItem(equalTo("jewelery")))
			    .log().body();		
		}
		
		
		@Test
		void testsCreateProduct() {
			
			Product requestBody=Payload.productPayload();
					
					given()
					    .contentType(ContentType.JSON)
					    .body(requestBody)
					.when()
					   .post(Routes.CREATE_PRODUCT)
					.then()
					    .statusCode(201)
					    .body("title",equalTo(requestBody.getTitle()))
					    .log().body();		
		}
		
		
		@Test
		void testsUpdateProduct() {
			
			Product requestBody=Payload.productPayload();
					
					given()
					    .pathParam("id", confiReader.getIntProperty("productId"))
					    .contentType(ContentType.JSON)
					    .body(requestBody)
					.when()
					   .put(Routes.UPDATE_PRODUCT)
					.then()
					    .statusCode(200)
					    .body("title",equalTo(requestBody.getTitle()))
					    .log().body();		
		}
		
		
		@Test
		void testsDeleteProduct() {
					
					given()
					    .pathParam("id", confiReader.getIntProperty("productId"))
					.when()
					   .delete(Routes.DELETE_PRODUCT)
					.then()
					    .statusCode(200);
		}
				
	
	
}
