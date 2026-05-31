package base;

import utils.EnvReader;
import io.restassured.RestAssured;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class BaseAPI {

    static {

        RestAssured.baseURI =
                EnvReader.get("BASE_URL");
    }

    protected Response get(String endpoint) {

        return given()
                .header("x-api-key",
                        EnvReader.get("API_KEY"))
                .when()
                .get(endpoint)
                .then()
                .extract()
                .response();
    }

    protected Response post(String endpoint,
                            Object body) {

        return given()
                .header("x-api-key",
                        EnvReader.get("API_KEY"))
                .header("Content-Type",
                        "application/json")
                .body(body)
                .when()
                .post(endpoint)
                .then()
                .extract()
                .response();
    }

    protected Response put(String endpoint,
                           Object body) {

        return given()
                .header("x-api-key",
                        EnvReader.get("API_KEY"))
                .header("Content-Type",
                        "application/json")
                .body(body)
                .when()
                .put(endpoint)
                .then()
                .extract()
                .response();
    }

    protected Response delete(String endpoint) {

        return given()
                .header("x-api-key",
                        EnvReader.get("API_KEY"))
                .when()
                .delete(endpoint)
                .then()
                .extract()
                .response();
    }
}