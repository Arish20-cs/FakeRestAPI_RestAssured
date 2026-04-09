package activities;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.lessThan;

import org.testng.annotations.Test;

public class DeleteActivity {
	@Test
	public void delete() {
		given()
		
		.when()
		.pathParam("id", 20)
		.delete("https://fakerestapi.azurewebsites.net/api/v1/Activities/{id}")
		.then()
		.statusCode(200)
		.assertThat()
		.statusLine(containsString("HTTP"))
		.time(lessThan(2000l))
		.log().all();
	}
}
