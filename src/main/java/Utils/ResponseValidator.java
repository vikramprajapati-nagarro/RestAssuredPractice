package Utils;

import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.ResponseSpecification;

public class ResponseValidator {

    ResponseSpecification responseSpec;

    public ResponseSpecification responseSpecification() {

        responseSpec = new ResponseSpecBuilder().expectStatusCode(200)
                .expectContentType(ContentType.JSON).build();

        return responseSpec;
    }
}
