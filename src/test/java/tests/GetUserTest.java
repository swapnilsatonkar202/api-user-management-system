package tests;

import base.baseTest;
import io.restassured.response.Response;
import org.testng.annotations.Test;
import org.testng.Assert;
import static io.restassured.RestAssured.*;

public class GetUserTest extends baseTest {
    @Test

    public void getsingleUser(){
       // Response response = get("/api/users/3");
       // Assert.assertEquals(response.getStatusCode(),200);

        baseURI = "https://reqres.in";
        Response response =
                given()
                        .when().get("/api/users/2")
                        .then().log().all().extract().response();
        // Status Code Validation
        Assert.assertEquals(response.getStatusCode(),200);
        // Response Body Validation
        Assert.assertEquals(response.jsonPath().getInt("data.id"), 2);
        Assert.assertNotNull(response.jsonPath().getString("data.email"));
        Assert.assertNotNull(response.jsonPath().getString("data.first_name"));


    }
}
