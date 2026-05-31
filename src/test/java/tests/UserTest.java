package tests;

import clients.UserClient;
import models.CreateUserRequest;
import models.UpdateUserRequest;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

public class UserTest {

    UserClient userClient =
            new UserClient();

    @Test
    public void getAllUsers() {

        Response response =
                userClient.getUsers();

        Assert.assertEquals(
                response.statusCode(),
                200
        );
    }

    @Test
    public void getUserById() {

        Response response =
                userClient.getUserById(2);

        Assert.assertEquals(
                response.statusCode(),
                200
        );

        Assert.assertEquals(
                response.jsonPath()
                        .getInt("data.id"),
                2
        );
    }

    @Test
    public void createUser() {

        CreateUserRequest request =
                new CreateUserRequest(
                        "reza",
                        "QA Engineer"
                );

        Response response =
                userClient.createUser(request);

        Assert.assertEquals(
                response.statusCode(),
                201
        );

        Assert.assertEquals(
                response.jsonPath()
                        .getString("name"),
                "reza"
        );
    }

    @Test
    public void updateUser() {

        UpdateUserRequest request =
                new UpdateUserRequest(
                        "reza",
                        "Senior QA"
                );

        Response response =
                userClient.updateUser(
                        2,
                        request
                );

        Assert.assertEquals(
                response.statusCode(),
                200
        );
    }

    @Test
    public void deleteUser() {

        Response response =
                userClient.deleteUser(2);

        Assert.assertEquals(
                response.statusCode(),
                204
        );
    }
}