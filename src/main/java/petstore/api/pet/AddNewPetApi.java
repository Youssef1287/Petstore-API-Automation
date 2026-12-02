package petstore.api.pet;

import petstore.utils.ApiConfig;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class AddNewPetApi {

    public static Response addPet(String GeneralId, String CategoryId, String TagsId,int StatusCode)
    {
        return RestAssured.given().log().all().contentType(ContentType.JSON)
                .body("{\n" +
                        "  \"id\": "+GeneralId+",\n" +
                        "  \"category\": {\n" +
                        "    \"id\": "+CategoryId+",\n" +
                        "    \"name\": \"string\"\n" +
                        "  },\n" +
                        "  \"name\": \"doggie\",\n" +
                        "  \"photoUrls\": [\n" +
                        "    \"string\"\n" +
                        "  ],\n" +
                        "  \"tags\": [\n" +
                        "    {\n" +
                        "      \"id\": "+TagsId+",\n" +
                        "      \"name\": \"string\"\n" +
                        "    }\n" +
                        "  ],\n" +
                        "  \"status\": \"available\"\n" +
                        "}")
                .post(ApiConfig.BASE_URL +PetConstants.ENDPOINT_PET)
                .then().statusCode(StatusCode).extract().response();

    }

    public static Response addPetWithInvalidId(String InvalidId)
    {
        return RestAssured.given().log().all().contentType(ContentType.JSON)
                .body("{\n" +
                        "  \"id\": \""+InvalidId+"\",\n" +
                        "  \"name\": \"doggie\",\n" +
                        "  \"photoUrls\": [\n" +
                        "    \"string\"\n" +
                        "  ],\n" +
                        "  \"status\": \"available\"\n" +
                        "}")
                .post(ApiConfig.BASE_URL +PetConstants.ENDPOINT_PET)
                .then().extract().response();//no status check: the test decides which error code is acceptable
    }
}
