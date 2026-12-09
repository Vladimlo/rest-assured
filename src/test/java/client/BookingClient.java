package client;

import com.google.gson.Gson;
import dto.BookingDTO;
import io.restassured.response.ValidatableResponse;
import spec.RqSpec;
import spec.RsSpec;

import java.util.Map;

import static io.restassured.RestAssured.given;

public class BookingClient {

    public ValidatableResponse postAuth(String username, String password) {
        return given().spec(RqSpec.postAuthRqSpec())
                .body(Map.of(
                        "username", username,
                        "password", password))
                .when()
                .post("/auth")
                .then().spec(RsSpec.postAuthRsPositiveSpec());
    }

    public ValidatableResponse postBooking(BookingDTO booking) {
        return given().spec(RqSpec.postBookingRqSpec())
                .body(new Gson().toJson(booking))
                .when()
                .post("/booking")
                .then().spec(RsSpec.postBookingRsPositiveSpec());
    }

    public ValidatableResponse getBooking(Integer bookingId) {
        return given().spec(RqSpec.getBookingRqSpec())
                .pathParam("id", bookingId)
                .when()
                .get("/booking/{id}")
                .then().spec(RsSpec.getBookingRsPositiveSpec());
    }

    public ValidatableResponse patchBooking(Integer bookingId, BookingDTO booking, String token) {
        return given().spec(RqSpec.patchBookingRqSpec())
                .cookie("token", token)
                .pathParam("id", bookingId)
                .body(new Gson().toJson(booking))
                .when()
                .patch("/booking/{id}")
                .then().spec(RsSpec.getBookingRsPositiveSpec());
    }
}
