package petstore.api.user;

import petstore.utils.ApiConfig;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class EditUserInfoApi {
    public static Response updateUser(String UserNameUrl, String UserId, String UserName, String UserPassword,String userStatusVariable, int StatusCode)
    {
        return RestAssured.given().log().all().contentType(ContentType.JSON)
                .body("{\n" +
                        "  \"id\": "+UserId+",\n" +
                        "  \"username\": \""+UserName+"\",\n" +
                        "  \"firstName\": \"string\",\n" +
                        "  \"lastName\": \"string\",\n" +
                        "  \"email\": \"string\",\n" +
                        "  \"password\": \""+UserPassword+"\",\n" +
                        "  \"phone\": \"string\",\n" +
                        "  \"userStatus\": "+userStatusVariable+"\n" +
                        "}")
                .put(ApiConfig.BASE_URL + UserConstants.ENDPOINT_USER +"/"+UserNameUrl)
                .then().statusCode(StatusCode).extract().response();
    }
}
