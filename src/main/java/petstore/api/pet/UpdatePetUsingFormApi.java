package petstore.api.pet;

import petstore.utils.ApiConfig;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class UpdatePetUsingFormApi {
    public static Response updatePetUsingForm(String id, int StatusCode)
    {
        return RestAssured.given().log().all().contentType(ContentType.URLENC)
                .formParams("status","available")
                .formParams("name","dog")

                .post(ApiConfig.BASE_URL +PetConstants.ENDPOINT_PET+"/"+id)
                .then().statusCode(StatusCode).extract().response();

    }
}
