package tests;

import io.restassured.response.Response;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import services.UserClient;

import static org.hamcrest.Matchers.*;

public class UserApiTests {

    private final UserClient userClient = new UserClient();
    private Response response;

    @BeforeClass
    public void setUp() {
        response = userClient.getUsers();
    }

    @Test(description = "1. Verify HTTP status code is 200 OK")
    public void verifyStatusCode() {
        response
                .then()
                .statusCode(200);
    }

    @Test(description = "Verify that the Content-Type header is present and correct")
    public void verifyResponseHeader() {
        response
                .then()
                .header("Content-Type", is(notNullValue()))
                .header("Content-Type", equalTo("application/json; charset=utf-8"));
    }


    @Test(description = "Verify that the response body contains exactly 10 users")
    public void verifyResponseBodySize() {
        response
                .then()
                .body("$", instanceOf(java.util.List.class))
                .body("size()", is(10));
    }

    @Test(description = "Verify data for the first user in the list")
    public void verifyFirstUserContent() {
        response
                .then()
                .body("[0].name", equalTo("Leanne Graham"))
                .body("[0].address.city", equalTo("Gwenborough"));
    }

}
