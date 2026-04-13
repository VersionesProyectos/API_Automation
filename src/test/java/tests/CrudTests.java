package tests;

import io.restassured.response.Response;
import models.Address;
import models.Company;
import models.Geo;
import models.User;
import org.testng.Assert;
import org.testng.annotations.Test;
import services.UserClient;

public class CrudTests {

    private final UserClient userClient = new UserClient();


    @Test(description = "Verify a specific user by ID")
    public void verifyUserById() {
        int targetId = 10;

        Response response = userClient.getUserById(targetId);

        User user = response.as(User.class);

        Assert.assertEquals(response.getStatusCode(), 200);
        Assert.assertEquals(user.getName(), "Clementina DuBuque");
        Assert.assertEquals(user.getEmail(), "Rey.Padberg@karina.biz");

        Assert.assertEquals(user.getAddress().getCity(), "Lebsackbury");
        Assert.assertEquals(user.getCompany().getName(), "Hoeger LLC");
        Assert.assertEquals(user.getAddress().getGeo().getLat(), "-38.2386");
    }

    @Test(description = "Bonus: Create User (POST) with JSON data")
    public void testCreateUser() {

        User newUser = new User();
        newUser.setName("Leanne Graham");
        newUser.setUsername("Bret");
        newUser.setEmail("Sincere@april.biz");

        Address address = new Address();
        address.setStreet("Kulas Light");
        address.setCity("Gwenborough");
        newUser.setAddress(address);

        Company company = new Company();
        company.setName("Romaguera-Crona");
        newUser.setCompany(company);

        Response response = userClient.createUser(newUser);

        User createdUser = response.as(User.class);

        Assert.assertEquals(response.getStatusCode(), 201);
        Assert.assertEquals(createdUser.getName(), "Leanne Graham");
        Assert.assertEquals(createdUser.getCompany().getName(), "Romaguera-Crona");
    }

    @Test(description = "Bonus: Update User (PUT) with JSON data")
    public void testUpdateUser() {

        User updatedData = new User();
        updatedData.setName("Ervin Howell");


        updatedData.setEmail("Shanna@melissa.tv");

        Address address = new Address();
        address.setZipcode("90566-7771");

        Geo geo = new Geo();
        geo.setLat("-43.9509");
        address.setGeo(geo);

        updatedData.setAddress(address);

        Response response = userClient.updateUser(2, updatedData);

        User updatedUser = response.as(User.class);

        Assert.assertEquals(response.getStatusCode(), 200);
        Assert.assertEquals(updatedUser.getName(), "Ervin Howell");
        Assert.assertNotNull(updatedUser.getAddress(), "The Address object should not be null");
        Assert.assertEquals(updatedUser.getAddress().getGeo().getLat(), "-43.9509");
    }

    @Test(description = "Bonus: Delete User (DELETE)")
    public void testDeleteUser() {

        Response response = userClient.deleteUser(10);

        Assert.assertEquals(response.getStatusCode(), 200, "The status should be 200");
    }

}
