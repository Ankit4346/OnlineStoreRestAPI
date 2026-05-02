package payloads;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Random;
import com.github.javafaker.Faker;

import pojo.Address;
import pojo.Cart;
import pojo.CartProduct;
import pojo.GeoLocation;
import pojo.Login;
import pojo.Name;
import pojo.Product;
import pojo.User;

public class Payload {

	public static final Faker faker=new Faker();
	public static final String [] categories= {"Electronics","Clothing","Furniture","Beauty","Books"};
	static final Random random=new Random();
	
	public static Product  productPayload() {
		
		String productName=faker.commerce().productName();
		Double price=Double.parseDouble(faker.commerce().price());
		String description=faker.lorem().sentence();
		String category=categories[random.nextInt(categories.length)];
		String image="https://picsum.photos/seed/picsum/200/300";
		
		return new Product(productName, price, description, category, image);
		
	}
	
     public static User  userPayload() {
		
    	 // Name
		String firstName=faker.name().firstName();
		String lastName=faker.name().lastName();
		Name name=new Name(firstName,lastName);
		
		//  GeoLocation
		String lat=faker.address().latitude();
		String lng=faker.address().longitude();
		GeoLocation geoLocation=new GeoLocation(lat,lng);
		
		// Address
		String city=faker.address().city();
		String street=faker.address().streetName();
		int number=random.nextInt();
		String zipCode=faker.address().zipCode();
		Address address=new Address(city,street,number,zipCode,geoLocation);
		
		String email=faker.internet().emailAddress();
		String password=faker.internet().password();
		String username=faker.name().username();
		String phone=faker.phoneNumber().cellPhone();
		
		return new User(email,username,password,name,address,phone);
		
	}
	
     public static Cart  cartPayload(int userId) {
    	 
    	 List<CartProduct> product=new ArrayList<>();
    	 
    	 int productId=random.nextInt(100);
    	 int quantity=random.nextInt(10)+1;    	 
    	 
    	 CartProduct cartProduct=new CartProduct(productId,quantity);
    	 
    	 product.add(cartProduct);  
    	 
    	 SimpleDateFormat outputFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.ENGLISH);// Define output date format
         String date = outputFormat.format(new Date());//Converting to String
    	 
    	 return new Cart(userId, date,product);
     }
     
     public static Login  loginPayload() {
    	 
    	 String username=faker.name().username();
    	 String password=faker.internet().password();
    	 
    	 return new Login(username,password);
    	 
     }
     
	
	
	
}
