package petstore.api.store;

import petstore.utils.ApiConfig;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class GetOrderByIdApi {
    public static Response getOrderById(String OrderID, int StatusCode)
    {

        return RestAssured.given().log().all().contentType(ContentType.JSON)
                .get(ApiConfig.BASE_URL +StoreConstants.ENDPOINT_STORE_ORDER+ "/"+OrderID).then().statusCode(StatusCode).extract().response();
    }
}
