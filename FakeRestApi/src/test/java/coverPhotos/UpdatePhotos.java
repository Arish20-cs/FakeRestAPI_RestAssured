package coverPhotos;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.is;
import static org.hamcrest.Matchers.lessThan;

import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import pojoClasses.Create_Photo;

public class UpdatePhotos {
	@Test
	public void update() {
		Create_Photo obj=new Create_Photo();
		obj.setId(23);
		obj.setIdBook(145);
		obj.setUrl("https://www.google.com");
		given()
		.contentType(ContentType.JSON)
		.body(obj)
		.pathParam("id", 23)
		.when()
		.put("https://fakerestapi.azurewebsites.net/api/v1/CoverPhotos/{id}")
		.then()
		.statusCode(200)
		.assertThat()
		.statusLine(containsString("HTTP"))
		.time(lessThan(5000l))
		.body("id", is(23))
		.log().all();
	}
}
