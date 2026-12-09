package steps;

import client.BookingClient;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import config.BookingConfig;
import dto.BookingDTO;
import lombok.Getter;

public class BookingSteps {

    private final BookingClient client = new BookingClient();
    private final Gson gson = new Gson();

    @Getter
    private Integer bookingId;
    @Getter
    private String token;

    public BookingSteps sendAuth() {
        sendAuth(BookingConfig.USERNAME, BookingConfig.PASSWORD);
        return this;
    }

    public BookingSteps sendAuth(String username, String password) {
        token = client.postAuth(username, password).extract().path("token");
        return this;
    }

    public BookingDTO sendCreateBooking(BookingDTO booking) {
        String response = client.postBooking(booking).extract().asString();
        JsonObject responseJson = gson.fromJson(response, JsonObject.class);

        bookingId = responseJson.get("bookingid").getAsInt();

        return gson.fromJson(responseJson.get("booking"), BookingDTO.class);
    }

    public BookingDTO sendGetBooking(Integer bookingId) {
        String response = client.getBooking(bookingId).extract().asString();

        return gson.fromJson(response, BookingDTO.class);
    }

    public BookingDTO sendUpdateBooking(Integer bookingId, BookingDTO booking, String token) {
        String response = client.patchBooking(bookingId, booking, token).extract().asString();

        return gson.fromJson(response, BookingDTO.class);
    }
}
