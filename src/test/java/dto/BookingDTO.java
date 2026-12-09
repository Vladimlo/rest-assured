package dto;

import com.google.gson.annotations.SerializedName;
import lombok.Builder;
import lombok.Value;

import java.util.Map;

@Value
@Builder(toBuilder = true)
public class BookingDTO {

    @SerializedName("firstname")
    String firstName;

    @SerializedName("lastname")
    String lastName;

    @SerializedName("totalprice")
    Integer totalPrice;

    @SerializedName("depositpaid")
    Boolean depositPaid;

    @SerializedName("bookingdates")
    Map<String, String> bookingDates;

    @SerializedName("additionalneeds")
    String additionalNeeds;
}
