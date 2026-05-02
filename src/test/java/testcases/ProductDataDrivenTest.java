package testcases;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import java.util.Map;
import org.testng.annotations.Test;
import io.restassured.http.ContentType;
import pojo.Product;
import routes.Routes;

public class ProductDataDrivenTest extends BaseClass{

	
	@Test(dataProvider="jsonDataProvider",dataProviderClass=utils.DataProviders.class)
	public void testDataDrivenUsingJsonFile(Map<String,String> data) {
		
		String title=data.get("title");
		double price=Double.parseDouble(data.get("price"));
		String description=data.get("description");
		String image=data.get("image");
		String category=data.get("category");
		
		Product product=new Product(title,price, description,image,category); 

		
		int productId=given()
		    .contentType(ContentType.JSON)
		    .body(product)
		.when()
		   .post(Routes.CREATE_PRODUCT)
		.then()
		    .statusCode(201)
		    .body("title",equalTo(product.getTitle()))
		    .log().body()
		    .extract().response().jsonPath().getInt("id");	
		
		System.out.println("Product Id =================> "+productId);
		
		
		given()
	    .pathParam("id", productId)
	.when()
	   .delete(Routes.DELETE_PRODUCT)
	.then()
	    .statusCode(200);
		
		System.out.println("Product Deleted =================> "+productId);
		
	}
	
	
}
