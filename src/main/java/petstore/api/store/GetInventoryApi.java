package petstore.api.store;

import petstore.utils.ApiConfig;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class GetInventoryApi {
    public static Response getInventory(int StatusCode)
    {

        return RestAssured.given().log().all().contentType(ContentType.JSON)
                .get(ApiConfig.BASE_URL +StoreConstants.ENDPOINT_STORE_INVENTORY).then().statusCode(StatusCode).extract().response();
    }
}
