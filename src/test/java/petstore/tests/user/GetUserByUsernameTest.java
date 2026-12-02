package petstore.tests.user;

import petstore.base.BaseTest;
import petstore.api.user.CreateUsersWithListApi;
import petstore.api.user.GetUserByUsernameApi;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import petstore.utils.SchemaValidator;
import petstore.utils.RetryUtils;

public class GetUserByUsernameTest extends BaseTest {
    @Test(dataProvider = "json_parsing",groups = {"RegressionTesting","SmokeTesting"})
    public void getValidUser(String data) throws Exception{

        SoftAssert softAssert = new SoftAssert();
        String Id[]=data.split(",");
        Response response = CreateUsersWithListApi.createUsersWithList(Id[0] , Id[1], Id[2],200);
        System.out.println("Response JSON Body: " + response.getBody().asString());//print response body
        JsonPath jsonPath = response.jsonPath();
        String message = jsonPath.getString("message");
       softAssert.assertEquals(message,"ok");
        String UserName = Id[1];
        Response response1 = RetryUtils.retry(() -> GetUserByUsernameApi.getUserByUsername(UserName,200));
        System.out.println("Response JSON Body2: " + response1.getBody().asString());//print response body
        JsonPath jsonPath1 = response1.jsonPath();
        SchemaValidator.validateSchema(response1, "user.json");
        softAssert.assertEquals(jsonPath1.getString("id"),Id[0]);
        softAssert.assertEquals(jsonPath1.getString("username"),Id[1]);
        softAssert.assertEquals(jsonPath1.getString("password"),Id[2]);

        softAssert.assertAll();

    }

    @Test(groups = {"RegressionTesting","NegativeTC"})
    public void getNonExistingUser() {
        SoftAssert softAssert = new SoftAssert();
        Response response = GetUserByUsernameApi.getUserByUsername("non_existing_user_999999",404);
        System.out.println("Response JSON Body: " + response.getBody().asString());//print response body
        softAssert.assertEquals(response.jsonPath().getString("message"),"User not found");
        softAssert.assertAll();
    }

    @DataProvider(name="json_parsing")
    public String[] jsonReader() throws Exception
    {
        return readData("testdata/user-test-data.json", "ValidUserData", "UserId", "UserName", "UserPassword");
    }
}
