package petstore.api.user;

import petstore.utils.ApiConfig;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class DeleteUserApi {
    public static Response deleteUser(String UserNameUrl, int StatusCode)
{

    return RestAssured.given().log().all().contentType(ContentType.JSON)
            .delete(ApiConfig.BASE_URL + UserConstants.ENDPOINT_USER +"/"+UserNameUrl).then().statusCode(StatusCode).extract().response();
}
}
