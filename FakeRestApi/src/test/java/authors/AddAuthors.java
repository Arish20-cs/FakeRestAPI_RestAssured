package authors;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.is;
import static org.hamcrest.Matchers.lessThan;

import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import pojoClasses.Create_Author;

public class AddAuthors {
	@Test
	public void create() {
		Create_Author obj=new Create_Author();
		obj.setId(23);
		obj.setIdBook(56);
		obj.setFirstName("Arish");
		obj.setLastName("Raman");
		given()
		.contentType(ContentType.JSON)
		.body(obj)
		.when()
		.post("https://fakerestapi.azurewebsites.net/api/v1/Authors")
		.then()
		.statusCode(200)
		.assertThat()
		.statusLine(containsString("HTTP"))
		.time(lessThan(5000l))
		.body("id", is(23))
		.log().all();
	}
}
