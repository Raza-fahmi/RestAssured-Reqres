package clients;

import base.BaseAPI;
import constants.Endpoints;
import io.restassured.response.Response;

public class UserClient extends BaseAPI {

    public Response getUsers() {

        return get(Endpoints.USERS);
    }

    public Response getUserById(int id) {

        return get(Endpoints.USERS + "/" + id);
    }

    public Response createUser(Object body) {

        return post(Endpoints.USERS, body);
    }

    public Response updateUser(int id,
                               Object body) {

        return put(
                Endpoints.USERS + "/" + id,
                body
        );
    }

    public Response deleteUser(int id) {

        return delete(
                Endpoints.USERS + "/" + id
        );
    }
}