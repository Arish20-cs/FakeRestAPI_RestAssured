package coverPhotos;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.lessThan;

import org.testng.annotations.Test;

public class GetByIdBook {
	@Test
	public void getByIdBook() {
		given()
		
		.when()
		.pathParam("idBook", 7)
		.get("https://fakerestapi.azurewebsites.net/api/v1/CoverPhotos/{idBook}")
		.then()
		.statusCode(200)
		.assertThat()
		.statusLine(containsString("HTTP"))
		.time(lessThan(2000l))
		.log().all();
		
	}
}
