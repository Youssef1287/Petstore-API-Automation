package petstore.tests.user;

import petstore.base.BaseTest;
import petstore.api.user.DeleteUserApi;
import io.restassured.response.Response;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import petstore.utils.SchemaValidator;
import petstore.utils.RetryUtils;
import petstore.api.user.CreateUsersWithListApi;
import petstore.api.user.GetUserByUsernameApi;

public class DeleteUserTest extends BaseTest {
    @Test(dataProvider = "json_parsing",groups = {"RegressionTesting","SmokeTesting"})
    public void deleteUserTest(String data) {
        SoftAssert softAssert = new SoftAssert();
        String Id[]=data.split(",");
        Response response = CreateUsersWithListApi.createUsersWithList(Id[0] , Id[1], Id[2],200);
        softAssert.assertEquals(response.jsonPath().getString("message"),"ok");

        Response response1 = RetryUtils.retry(() -> DeleteUserApi.deleteUser(Id[1],200));
        System.out.println("Response JSON Body: " + response1.getBody().asString());//print response body
        SchemaValidator.validateSchema(response1, "api-response.json");

        //the user must be gone after the delete
        Response response2 = RetryUtils.retry(() -> GetUserByUsernameApi.getUserByUsername(Id[1],404));
        softAssert.assertEquals(response2.jsonPath().getString("message"), "User not found");
        softAssert.assertAll();
    }

    @Test(groups ={ "NegativeTC","RegressionTesting"})
    public void deleteNonExistingUser()
    {
        SoftAssert softAssert = new SoftAssert();
        String UserName="nagy";
        Response response1 = DeleteUserApi.deleteUser(UserName,404);
        System.out.println("Response JSON Body2: " + response1.getBody().asString());//print response body
        softAssert.assertTrue(response1.getBody().asString().isEmpty(), "Response body is not empty");
        softAssert.assertAll();
    }

    @DataProvider(name="json_parsing")
    public String[] jsonReader() throws Exception
    {
        return readData("testdata/user-test-data.json", "DeleteUserData", "UserId", "UserName", "UserPassword");
    }
}
