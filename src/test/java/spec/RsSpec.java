package spec;

import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.filter.log.LogDetail;
import io.restassured.module.jsv.JsonSchemaValidator;
import io.restassured.specification.ResponseSpecification;
import org.hamcrest.Matchers;

public class RsSpec {

    private static final ResponseSpecification baseSpec = new ResponseSpecBuilder()
            .log(LogDetail.ALL)
            .build();

    public static ResponseSpecification postAuthRsPositiveSpec() {
        return new ResponseSpecBuilder()
                .addResponseSpecification(baseSpec)
                .expectStatusCode(200)
                .expectBody("token", Matchers.allOf(
                        Matchers.notNullValue(),
                        Matchers.not(Matchers.blankOrNullString())
                ))
                .build();
    }

    public static ResponseSpecification postBookingRsPositiveSpec() {
        return new ResponseSpecBuilder()
                .addResponseSpecification(baseSpec)
                .expectStatusCode(200)
                .expectBody(JsonSchemaValidator.matchesJsonSchemaInClasspath(
                        "schema/Booking_POST200.json"))
                .build();
    }

    public static ResponseSpecification getBookingRsPositiveSpec() {
        return new ResponseSpecBuilder()
                .addResponseSpecification(baseSpec)
                .expectStatusCode(200)
                .expectBody(JsonSchemaValidator.matchesJsonSchemaInClasspath(
                        "schema/Booking_GET200.json"
                ))
                .build();
    }
}
