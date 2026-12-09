package utils;

import dto.BookingDTO;

import java.util.Map;

public class TestDataGenerator {

    public static BookingDTO getBookingDTO() {
        return BookingDTO
                .builder()
                .firstName("Jin")
                .lastName("Brown")
                .totalPrice((int) (Math.random() * 1000))
                .depositPaid(true)
                .bookingDates(Map.of(
                        "checkin", "2018-01-01",
                        "checkout", "2019-01-01"
                ))
                .additionalNeeds("Breakfast")
                .build();
    }

    public static BookingDTO getEmptyBookingDTO() {
        return BookingDTO.builder().build();
    }
}
