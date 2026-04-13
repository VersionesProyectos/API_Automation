package services;


import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.qameta.allure.restassured.AllureRestAssured;
import models.User;

import static io.restassured.RestAssured.given;

public class UserClient {
    private final RequestSpecification requestSpec;

    public UserClient() {
        this.requestSpec = new RequestSpecBuilder()
                .setBaseUri("https://jsonplaceholder.typicode.com")
                .setContentType(ContentType.JSON)
                .addFilter(new AllureRestAssured())
                .build();
    }
    public Response getUserById(int id) {
        return given()
                .spec(requestSpec)
                .when()
                .get("/users/" + id);
    }

    public Response getUsers() {
        return given()
                .spec(requestSpec)
                .when()
                .get("/users");
    }

    public Response createUser(User user) {
        return given()
                .spec(requestSpec)
                .body(user)
                .when()
                .post("/users");
    }

    public Response updateUser(int id, User user) {
        return given()
                .spec(requestSpec)
                .body(user)
                .when()
                .put("/users/" + id);
    }

    public Response deleteUser(int id) {
        return given()
                .spec(requestSpec)
                .when()
                .delete("/users/" + id);
    }
}
