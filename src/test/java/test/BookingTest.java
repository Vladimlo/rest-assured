package test;

import dto.BookingDTO;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import steps.BookingSteps;
import utils.TestDataGenerator;

@Test
public class BookingTest {

    BookingSteps steps;

    @BeforeMethod
    public void setUp() {
        steps = new BookingSteps();
    }

    @Test(description = "Проверка POST + GET -> PATCH + GET")
    public void SmokeTest() {
        BookingDTO expected = TestDataGenerator.getBookingDTO();
        BookingDTO actualBooking = steps.sendCreateBooking(expected);
        Assert.assertEquals(expected, actualBooking, "Не корректная созданная бронь");

        actualBooking = steps.sendGetBooking(steps.getBookingId());
        Assert.assertEquals(expected, actualBooking, "Не корректная бронь получена в ответ на GET");

        BookingDTO updatedFields = TestDataGenerator.getEmptyBookingDTO().toBuilder()
                .firstName("Newname")
                .lastName("Newlastname")
                .depositPaid(false)
                .build();
        actualBooking = steps.sendAuth().sendUpdateBooking(steps.getBookingId(), updatedFields, steps.getToken());
        expected = expected.toBuilder()
                .firstName(updatedFields.getFirstName())
                .lastName(updatedFields.getLastName())
                .depositPaid(updatedFields.getDepositPaid())
                .build();
        Assert.assertEquals(expected, actualBooking, "Не корректная бронь получена в ответ на PATCH");

        actualBooking = steps.sendGetBooking(steps.getBookingId());
        Assert.assertEquals(expected, actualBooking,
                "Не корректная бронь получена в ответе на GET после редактирования");
    }
}
