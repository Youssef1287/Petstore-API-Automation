package petstore.api.store;

import petstore.utils.ApiConfig;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class DeleteOrderApi {
    public static Response deleteOrder(String PetID, int StatusCode)
    {

        return RestAssured.given().log().all().contentType(ContentType.JSON)
                .delete(ApiConfig.BASE_URL +StoreConstants.ENDPOINT_STORE_ORDER+ "/"+PetID).then().statusCode(StatusCode).extract().response();
    }
}
