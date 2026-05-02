package testcases;

import static io.restassured.RestAssured.given;
import org.testng.annotations.Test;
import io.restassured.module.jsv.JsonSchemaValidator;
import routes.Routes;

public class SchemaTests extends BaseClass{

	
	@Test
	void testsProductSchema() {
		
		given()
		    .pathParam("id", confiReader.getIntProperty("productId"))
		.when()
		   .get(Routes.GET_PRODUCT_BY_ID)
		.then()
		    .body(JsonSchemaValidator.matchesJsonSchemaInClasspath("productSchema.json"));
		
	}
	
	@Test
	void testsUserSchema() {
		
		given()
		    .pathParam("id", confiReader.getIntProperty("userId"))
		.when()
		   .get(Routes.GET_USER_BY_ID)
		.then()
		.body(JsonSchemaValidator.matchesJsonSchemaInClasspath("userSchema.json"));
		
	}
	
	@Test
	 public void testsCartSchema() {
    	int cartId = confiReader.getIntProperty("cartId");
        given()
            .pathParam("id", cartId)
            .when()
                .get(Routes.GET_CART_BY_ID)
            .then()
            .body(JsonSchemaValidator.matchesJsonSchemaInClasspath("cartSchema.json"));
    }	
	
}
