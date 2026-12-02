package petstore.api.pet;

import petstore.utils.ApiConfig;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class GetPetByStatusApi {
    public static Response getPetsByStatus(String StatusState, int StatusCode)
{
    String ENDPOINT_GETPETSTATUS="/findByStatus";
    return RestAssured.given().log().all().contentType(ContentType.JSON).queryParam("status",StatusState)
            .get(ApiConfig.BASE_URL +PetConstants.ENDPOINT_PET+ENDPOINT_GETPETSTATUS).then().statusCode(StatusCode).extract().response();
}
}
