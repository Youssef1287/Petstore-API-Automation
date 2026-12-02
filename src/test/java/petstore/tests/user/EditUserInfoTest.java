package petstore.tests.user;

import petstore.api.user.CreateUsersWithListApi;
import petstore.api.user.EditUserInfoApi;
import petstore.base.BaseTest;
import petstore.utils.RetryUtils;
import petstore.utils.SchemaValidator;
import io.restassured.response.Response;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class EditUserInfoTest extends BaseTest {

    @Test(dataProvider = "json_parsing",groups = {"RegressionTesting","SmokeTesting"})
    public void editUserWithValidData(String data) {

        SoftAssert softAssert = new SoftAssert();
        String Id[] = data.split(",");
        //Id[0..2] = the user to create, Id[3..6] = the new values to edit it with
        Response response = CreateUsersWithListApi.createUsersWithList(Id[0], Id[1], Id[2], 200);
        System.out.println("Response JSON Body: " + response.getBody().asString());//print response body
        softAssert.assertEquals(response.jsonPath().getString("message"), "ok");

        String UserName = Id[1];
        Response response1 = RetryUtils.retry(() -> EditUserInfoApi.updateUser(UserName, Id[3], Id[4], Id[5], Id[6], 200));
        System.out.println("Response JSON Body After Edited: " + response1.getBody().asString());//print response body

        SchemaValidator.validateSchema(response1, "api-response.json");
        softAssert.assertEquals(response1.jsonPath().getString("message"), Id[3]);
        softAssert.assertAll();
    }

    @DataProvider(name="json_parsing")
    public String[] jsonReader() throws Exception
    {
        return readData("testdata/user-test-data.json", "EditUserData",
                "UserId", "UserName", "UserPassword", "NewUserId", "NewUserName", "NewUserPassword", "NewUserStatus");
    }

}
