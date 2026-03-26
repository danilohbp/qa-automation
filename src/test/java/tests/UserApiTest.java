package tests;

import api.UserApi;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import models.UserRequest;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class UserApiTest {

    private final UserApi userApi = new UserApi();

    @BeforeEach
    void setUp() {
        RestAssured.reset();
    }

    @Test
    void shouldCreateUserSuccessfully() {
        UserRequest request = new UserRequest("Danilo", "QA Engineer");

        Response response = userApi.createUser(request);
        response.then().log().body();

        Assertions.assertEquals(201, response.statusCode());
        Assertions.assertEquals("Danilo", response.jsonPath().getString("name"));
        Assertions.assertEquals("QA Engineer", response.jsonPath().getString("job"));
    }

    @Test
    void shouldGetUserSuccessfully() {
        Response response = userApi.getUser(2);

        Assertions.assertEquals(200, response.statusCode());
        Assertions.assertEquals("Janet", response.jsonPath().getString("data.first_name"));
    }
}
