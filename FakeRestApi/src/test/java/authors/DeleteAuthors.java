package authors;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.lessThan;

import org.testng.annotations.Test;

public class DeleteAuthors {
	@Test
	public void delete() {
		given()
		.pathParam("id", 7)
		.when()
		.delete("https://fakerestapi.azurewebsites.net/api/v1/Authors/{id}")
		.then()
		.statusCode(200)
		.assertThat()
		.statusLine(containsString("HTTP"))
		.time(lessThan(2000l))
		.log().all();
	}
}
