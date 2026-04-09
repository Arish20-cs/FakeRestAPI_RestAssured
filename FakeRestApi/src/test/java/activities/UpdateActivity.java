package activities;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.is;
import static org.hamcrest.Matchers.lessThan;

import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import pojoClasses.Pojo_Create;

public class UpdateActivity {
	@Test
	public void update() {
		Pojo_Create obj=new Pojo_Create();
		
		obj.setId(23);
		obj.setTitle("Draw");
		obj.setDueDate("2026-03-12T02:38:55.065Z");
		obj.setCompleted(true);
		
		given()
		.contentType(ContentType.JSON)
		.body(obj)
		.pathParam("id", 23)
		.when()
		.put("https://fakerestapi.azurewebsites.net/api/v1/Activities/{id}")
		.then()
		.statusCode(200)
		.assertThat()
		.statusLine(containsString("HTTP"))
		.time(lessThan(5000l))
		.body("id", is(23))
		.log().all();
	}
}
