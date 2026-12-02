package petstore.tests.user;

import petstore.base.BaseTest;
import petstore.api.user.CreateUsersWithListApi;
import petstore.api.user.LogoutUserApi;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import petstore.utils.SchemaValidator;

public class LogoutUserTest extends BaseTest {
    @Test(dataProvider = "json_parsing",groups = {"RegressionTesting","SmokeTesting"})
    public void logoutUserTest(String data) {

    SoftAssert softAssert = new SoftAssert();
    String Id[]=data.split(",");
    Response response = CreateUsersWithListApi.createUsersWithList(Id[0] , Id[1], Id[2],200);
    System.out.println("Response JSON Body: " + response.getBody().asString());//print response body
    JsonPath jsonPath = response.jsonPath();
    String message = jsonPath.getString("message");
    softAssert.assertEquals(message,"ok");

    Response response1 = LogoutUserApi.logoutUser(200);
    System.out.println("Response JSON Body2: " + response1.getBody().asString());//print response body
    SchemaValidator.validateSchema(response1, "api-response.json");
    softAssert.assertEquals(response1.jsonPath().getString("message"), "ok");
    softAssert.assertAll();

}

    @DataProvider(name="json_parsing")
    public String[] jsonReader() throws Exception
    {
        return readData("testdata/user-test-data.json", "ValidUserData", "UserId", "UserName", "UserPassword");
    }

}
