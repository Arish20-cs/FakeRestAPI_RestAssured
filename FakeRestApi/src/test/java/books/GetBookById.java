package books;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.lessThan;

import org.testng.annotations.Test;

public class GetBookById {
	@Test
	public void getBookById() {
		given()
		
		.when()
		.pathParam("id", 7)
		.get("https://fakerestapi.azurewebsites.net/api/v1/Books/{id}")
		.then()
		.statusCode(200)
		.assertThat()
		.statusLine(containsString("HTTP"))
		.time(lessThan(2000l))
		.log().all();
		
	}
}
