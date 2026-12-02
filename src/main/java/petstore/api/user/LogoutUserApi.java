package petstore.api.user;

import petstore.utils.ApiConfig;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class LogoutUserApi {
    public static Response logoutUser(int StatusCode)
    {
        return RestAssured.given().log().all().contentType(ContentType.JSON)
                .get(ApiConfig.BASE_URL + UserConstants.ENDPOINT_USER+"/logout").then().statusCode(StatusCode).extract().response();
    }
}
