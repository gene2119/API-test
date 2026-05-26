package restfulBooker;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.junit.Assert;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static io.restassured.RestAssured.given;
import static org.junit.Assert.assertNotNull;


public class BookingTest {

    private static final String URL = "https://restful-booker.herokuapp.com";


    public String createAuth() {

        String requestBody = """
                { "username" : "admin",
                 "password" : "password123"
                }
                """;
        return given()
                .contentType(ContentType.JSON)
                .body(requestBody)
                .when()
                .post(URL + "/auth")
                .then()
                .statusCode(200)
                .extract().path("token");
    }

    @Test
    public void createAuthTest() {

        String requestBody = """
                 {
                 "username" : "admin",
                 "password" : "password123"
                 }
                """;
        Response response = RestAssured.given()
                .contentType(ContentType.JSON)
                .body(requestBody)
                .when()
                .post(URL + "/auth")
                .then()
                .statusCode(200)
                .extract().response();
        String token = response.jsonPath().getString("token");
        Assertions.assertNotNull(token);

    }

    @Test
    public void getBookingByIdTest() {
        Response response = given()
                .when()
                .get(URL + "/booking/1");
        response.then().statusCode(200);
        String firstName = response.jsonPath().getString("firstname");
        assertNotNull(firstName);
    }

    @Test
    public void getAllBookingsTest() {
        Response response = given()
                .when()
                .get(URL + "/booking");
        response.then().statusCode(200);
        ArrayList bookingList = response.jsonPath().getJsonObject("booking");
        assertNotNull(bookingList);
    }

    @Test
    public void createBookingTest() {
        String requestBody = """
                {
                                "firstname": "Anna",
                                "lastname": "Ivanova",
                                "totalprice": 150,
                                "depositpaid": true,
                                "bookingdates": {
                                    "checkin": "2025-01-01",
                                    "checkout": "2025-01-10"
                                },
                                "additionalneeds": "Breakfast"
                }
                
                """;

        Response response = given()
                .header("Content-Type", "Application/json")
                .body(requestBody)
                .when()
                .post(URL + "/booking");
        response.then().statusCode(200);
        int bookingId = response.jsonPath().getInt("bookingid");
        Assertions.assertTrue(bookingId > 0);
    }

    @Test
    public void updateBookingTest() {

        String token = createAuth();

        String requestBody = """
                
                {
                    "firstname": "Rita",
                        "lastname": "Petrova",
                        "totalprice": 950,
                        "depositpaid": true,
                        "bookingdates": {
                    "checkin": "2025-10-01",
                            "checkout": "2025-10-31"
                },
                    "additionalneeds": "Breakfast"
                }
                
                """;

        Response response = given()
                .cookie("token",token)
                .header("Content-Type", "Application/Json")
                .body(requestBody)
                .when()
                .put(URL + "/booking/1");
        response.then().statusCode(200);
        Assertions.assertEquals("Rita", response.jsonPath().getString("firstname"));

    }

    @Test
    public void deleteBookingTest() {

        String token = createAuth();

        Response response = given()
                .cookie("token",token)
                .when()
                .delete(URL + "/booking/1");
        response.then().statusCode(201);
        Assertions.assertEquals(201, response.statusCode());

    }

    @Test
    public void updatePartOfBookingTest() {
        String token = createAuth();

        String requestBody = """
                {
                "firstname": "Rita",
                "lastname": "Petrova"
                }
                """;

        Response response = given()
                .cookie("token",token)
                .header("Content-Type", "Application/json")
                .body(requestBody)
                .when()
                .patch(URL + "/booking/1");
        response.then().statusCode(200);
        Assertions.assertEquals("Rita", response.jsonPath().getString("firstname"));
        Assertions.assertEquals("Petrova", response.jsonPath().getString("lastname"));


    }
}
