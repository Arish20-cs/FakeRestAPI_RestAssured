package activities;

import static org.hamcrest.Matchers.*;
import static org.hamcrest.Matchers.containsString;

import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import pojoClasses.Pojo_Create;

import static io.restassured.RestAssured.*;

public class CreateActivity {
//https://fakerestapi.azurewebsites.net/api/v1/Activities
	@Test
	public void create() {
		Pojo_Create obj=new Pojo_Create();
		obj.setId(23);
		obj.setTitle("Draw");
		obj.setDueDate("2026-03-12T02:38:55.065Z");
		obj.setCompleted(false);
		given()
		.contentType(ContentType.JSON)
		.body(obj)
		.when()
		.post("https://fakerestapi.azurewebsites.net/api/v1/Activities")
		.then()
		.statusCode(200)
		.assertThat()
		.statusLine(containsString("HTTP"))
		.time(lessThan(5000l))
		.body("id", is(23))
		.log().all();
	}
}
