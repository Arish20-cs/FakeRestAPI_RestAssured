package authors;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.is;
import static org.hamcrest.Matchers.lessThan;

import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import pojoClasses.Create_Author;

public class UpdateAuthors {
	@Test
	public void update() {
		Create_Author obj=new Create_Author();
		obj.setId(23);
		obj.setIdBook(56);
		obj.setFirstName("hsira");
		obj.setLastName("ayvid");
		given()
		.contentType(ContentType.JSON)
		.body(obj)
		.pathParam("id", 23)
		.when()
		.put("https://fakerestapi.azurewebsites.net/api/v1/Authors/{id}")
		.then()
		.statusCode(200)
		.assertThat()
		.statusLine(containsString("HTTP"))
		.time(lessThan(5000l))
		.body("id", is(23))
		.log().all();
	}
}
