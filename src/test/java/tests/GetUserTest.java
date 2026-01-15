package tests;

import base.baseTest;
import io.restassured.response.Response;
import org.testng.annotations.Test;
import org.testng.Assert;
import static io.restassured.RestAssured.*;

public class GetUserTest extends baseTest {
    @Test

    public void getsingleUser(){
        Response response = get("/api/users/2");
        Assert.assertEquals(response.getStatusCode(),200);
    }
}
