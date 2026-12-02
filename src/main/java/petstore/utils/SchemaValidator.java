package petstore.utils;

import io.restassured.response.Response;

import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;

public class SchemaValidator {

    // schemas live in src/main/resources/schemas (shipped inside the jar with this class)
    public static void validateSchema(Response response, String SchemaFile)
    {
        response.then().assertThat().body(matchesJsonSchemaInClasspath("schemas/" + SchemaFile));
    }
}
