package petstore.api.user;

import petstore.utils.ApiConfig;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class GetUserByUsernameApi {
    public static Response getUserByUsername(String UserName,int StatusCode)
    {

        return RestAssured.given().log().all().contentType(ContentType.JSON)
                .get(ApiConfig.BASE_URL + UserConstants.ENDPOINT_USER +"/"+UserName).then().statusCode(StatusCode).extract().response();
    }
}
