package tests;

import base.baseTest;
import io.restassured.response.Response;
import org.junit.Test;
import org.testng.Assert;

import static io.restassured.RestAssured.given;

public class DeleteUserTest  extends baseTest {
    @Test
    public void deleteUser() {

        Response response =
                given()
                        .when()
                        .delete("/api/users/2")
                        .then()
                        .log().all()
                        .extract().response();

        // Status Code Validation
        Assert.assertEquals(response.getStatusCode(), 204);

        // Response Body Validation (Should be empty)
        Assert.assertEquals(response.getBody().asString(), "");
    }
}

