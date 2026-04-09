package activities;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.lessThan;

import org.testng.annotations.Test;

public class GetAllActivities {
	@Test
	public void getAllActivities() {
		given()
		
		.when()
		.get("https://fakerestapi.azurewebsites.net/api/v1/Activities")
		.then()
		.statusCode(200)
		.assertThat()
		.statusLine(containsString("HTTP"))
		.time(lessThan(2000l))
		.log().all();
	}
}
