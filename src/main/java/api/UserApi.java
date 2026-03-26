package api;

import models.UserRequest;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class UserApi {
    public Response createUser(UserRequest request) {
        return given(ApiClient.request())
                .body(request)
                .when()
                .post("/users");
    }

    public Response getUser(int id) {
        return given(ApiClient.request())
                .when()
                .get("/users/" + id);
    }
}
