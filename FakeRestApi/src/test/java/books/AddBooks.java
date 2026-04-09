package books;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.is;
import static org.hamcrest.Matchers.lessThan;

import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import pojoClasses.Add_Books;

public class AddBooks {
	@Test
	public void create() {
		Add_Books obj=new Add_Books();
		obj.setId(23);
		obj.setTitle("Hsirayvid");
		obj.setDescription("Adventures");
		obj.setPageCount(143);
		obj.setExcerpt("ex");
		obj.setPublishDate("2026-03-12T03:37:18.651Z");
		given()
		.contentType(ContentType.JSON)
		.body(obj)
		.when()
		.post("https://fakerestapi.azurewebsites.net/api/v1/Books")
		.then()
		.statusCode(200)
		.assertThat()
		.statusLine(containsString("HTTP"))
		.time(lessThan(5000l))
		.body("id", is(23))
		.log().all();
	}
}
