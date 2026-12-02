package petstore.api.user;

import petstore.utils.ApiConfig;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class LoginUserApi {
    public static Response loginNewUser(String UserName,String UserPassword,int StatusCode)
    {
        return RestAssured.given().log().all().contentType(ContentType.JSON).queryParam("username", UserName)
            .queryParam("password", UserPassword)
                .get(ApiConfig.BASE_URL + UserConstants.ENDPOINT_USER+"/login").then().statusCode(StatusCode).extract().response();
    }
}
