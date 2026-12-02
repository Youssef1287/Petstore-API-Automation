package petstore.api.store;

import petstore.utils.ApiConfig;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class PlaceOrderForPetApi {
    public static Response placeOrder(String OrderId, String PetId, String Quantity, int StatusCode)
    {
        return RestAssured.given().log().all().contentType(ContentType.JSON)
                .body("{\n" +
                        "  \"id\":"+OrderId+",\n" +
                        "  \"petId\": "+PetId+",\n" +
                        "  \"quantity\": "+Quantity+",\n" +
                        "  \"shipDate\": \"2025-04-22T15:43:06.581Z\",\n" +
                        "  \"status\": \"placed\",\n" +
                        "  \"complete\": true\n" +
                        "}")
                .post(ApiConfig.BASE_URL +StoreConstants.ENDPOINT_STORE_ORDER)
                .then().statusCode(StatusCode).extract().response();

    }

    public static Response placeOrderWithInvalidBody()
    {
        return RestAssured.given().log().all().contentType(ContentType.JSON)
                .body("{\n" +
                        "  \"id\": \"invalid_order_id\",\n" +
                        "  \"petId\": \"abc\",\n" +
                        "  \"quantity\": 1\n" +
                        "}")
                .post(ApiConfig.BASE_URL +StoreConstants.ENDPOINT_STORE_ORDER)
                .then().extract().response();//no status check: the test decides which error code is acceptable
    }
}
