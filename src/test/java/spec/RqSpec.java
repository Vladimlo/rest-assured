package spec;

import config.BookingConfig;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.filter.log.LogDetail;
import io.restassured.specification.RequestSpecification;

public class RqSpec {

    private static final RequestSpecification baseSpec = new RequestSpecBuilder()
            .setBaseUri(BookingConfig.BASE_URI)
            .addHeader("Content-Type", "application/json")
            .log(LogDetail.METHOD)
            .log(LogDetail.URI)
            .log(LogDetail.BODY)
            .build();

    public static RequestSpecification postAuthRqSpec() {
        return new RequestSpecBuilder()
                .addRequestSpecification(baseSpec).build();
    }

    public static RequestSpecification postBookingRqSpec() {
        return new RequestSpecBuilder()
                .addRequestSpecification(baseSpec).build();
    }

    public static RequestSpecification getBookingRqSpec() {
        return new RequestSpecBuilder()
                .addRequestSpecification(baseSpec).build();
    }

    public static RequestSpecification patchBookingRqSpec() {
        return new RequestSpecBuilder()
                .addRequestSpecification(baseSpec)
                .log(LogDetail.HEADERS)
                .build();
    }
}
