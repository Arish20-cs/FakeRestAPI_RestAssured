package users;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.is;
import static org.hamcrest.Matchers.lessThan;

import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import pojoClasses.Create_Users;

public class UpdateUsers {
	@Test
	public void update() {
		
			Create_Users obj=new Create_Users();
			obj.setId(23);
			obj.setUserName("Arish");
			obj.setPassword("4567");
			given()
			.contentType(ContentType.JSON)
			.body(obj)
			.when()
			.post("https://fakerestapi.azurewebsites.net/api/v1/Users")
			.then()
			.statusCode(200)
			.assertThat()
			.statusLine(containsString("HTTP"))
			.time(lessThan(5000l))
			.body("id", is(23))
			.log().all();
		}
	}

