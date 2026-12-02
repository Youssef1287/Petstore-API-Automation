package petstore.api.pet;

import petstore.utils.ApiConfig;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class UpdatePetApi {
    public static Response updatePet(String GeneralId, String CategoryId, String TagsId,int StatusCode)
    {
        return updatePet(GeneralId, CategoryId, TagsId, "doggie", "available", StatusCode);
    }

    public static Response updatePet(String GeneralId, String CategoryId, String TagsId, String PetName, String PetStatus, int StatusCode)
    {
        return RestAssured.given().log().all().contentType(ContentType.JSON)
                .body("{\n" +
                        "  \"id\": "+GeneralId+",\n" +
                        "  \"category\": {\n" +
                        "    \"id\": "+CategoryId+",\n" +
                        "    \"name\": \"string\"\n" +
                        "  },\n" +
                        "  \"name\": \""+PetName+"\",\n" +
                        "  \"photoUrls\": [\n" +
                        "    \"string\"\n" +
                        "  ],\n" +
                        "  \"tags\": [\n" +
                        "    {\n" +
                        "      \"id\": "+TagsId+",\n" +
                        "      \"name\": \"string\"\n" +
                        "    }\n" +
                        "  ],\n" +
                        "  \"status\": \""+PetStatus+"\"\n" +
                        "}")
                .put(ApiConfig.BASE_URL +PetConstants.ENDPOINT_PET)
                .then().statusCode(StatusCode).extract().response();

    }
}
