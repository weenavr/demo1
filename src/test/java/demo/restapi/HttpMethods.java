package demo.restapi;


import org.testng.Assert;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;
import io.restassured.response.Response;

public class HttpMethods {
	
	
	@Test
	
	void getBooks() {
		Response response = given()
		.pathParam("id","1")
		.when()
		.get("http://localhost:3000/books/{id}")
		.then()
		.statusCode(200)
		.extract().response();
		
		Book book = response.as(Book.class);	
		
		Assert.assertEquals(book.getId(),"1");
	}
	@Test
     void getCustomer() {
    	 given()
    	 .queryParam("name","Anu")
    	 .when()
    	 .get("http://localhost:3000/customers")
    	  .then()
    	 .statusCode(200)
    	 .log().all();
     }
	
	@Test
	void createOrder() {
		Order order = new Order(1004,101,1,2,"Ordered");
		given()
		.body(order)
		.when()
		.post("http://localhost:3000/orders")
		.then()
		.statusCode(201)
		.log().all();
		
		
	}
	
	@Test
	
	void updateCustomer() {
		
		Customer customer = new Customer( 101,"Anu","anu98@gmail.com","9876543210","Kochi");
		given()
		.pathParam("id",101)
		.body(customer)
		.when()
		.put("http://localhost:3000/customers/{id}")
		.then()
		.statusCode(200)
		.log().all();
	}
	
	@Test
	void deleteCustomer() {
		given()
		.pathParam("id", 106)
		.when()
		.delete("http://localhost:3000/customers/{id}")
		.then()
		.statusCode(200)
		.log().all();
		}
	
	
	
	

}


