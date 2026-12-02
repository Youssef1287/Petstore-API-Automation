package petstore.api.pet;

import petstore.utils.ApiConfig;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class DeletePetApi {
    public static Response deletePet(String PetID, int StatusCode)
    {

        return RestAssured.given().log().all().contentType(ContentType.JSON)
                .delete(ApiConfig.BASE_URL +PetConstants.ENDPOINT_PET+ "/"+PetID).then().statusCode(StatusCode).extract().response();
    }
}
