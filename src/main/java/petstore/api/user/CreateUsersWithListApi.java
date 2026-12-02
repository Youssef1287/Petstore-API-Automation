package petstore.api.user;

import petstore.utils.ApiConfig;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class CreateUsersWithListApi {

    public static Response createUsersWithList(String UserId,String UserName, String UserPassword, int StatusCode)
    {
        return RestAssured.given().log().all().contentType(ContentType.JSON)
                .body("[\n" +
                        "  {\n" +
                        "    \"id\": "+UserId+",\n" +
                        "    \"username\": \""+UserName+"\",\n" +
                        "    \"firstName\": \"string\",\n" +
                        "    \"lastName\": \"string\",\n" +
                        "    \"email\": \"string\",\n" +
                        "    \"password\": \""+UserPassword+"\",\n" +
                        "    \"phone\": \"string\",\n" +
                        "    \"userStatus\": 0\n" +
                        "  }\n" +
                        "]")
                .post(ApiConfig.BASE_URL + UserConstants.ENDPOINT_USER + "/createWithList")
                .then().statusCode(StatusCode).extract().response();

    }

    public static Response createUsersWithListNoBody(int StatusCode)
    {
        return RestAssured.given().log().all().contentType(ContentType.JSON)
                .post(ApiConfig.BASE_URL + UserConstants.ENDPOINT_USER + "/createWithList")
                .then().statusCode(StatusCode).extract().response();

    }

}
