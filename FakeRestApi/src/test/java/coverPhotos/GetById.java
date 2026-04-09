package coverPhotos;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.lessThan;

import org.testng.annotations.Test;

public class GetById {
	@Test
	public void getById() {
		given()
		
		.when()
		.pathParam("id", 7)
		.get("https://fakerestapi.azurewebsites.net/api/v1/CoverPhotos/{id}")
		.then()
		.statusCode(200)
		.assertThat()
		.statusLine(containsString("HTTP"))
		.time(lessThan(2000l))
		.log().all();
		
	}
}
