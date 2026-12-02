package petstore.tests.user;

import petstore.base.BaseTest;
import petstore.api.user.CreateUsersWithListApi;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import petstore.utils.SchemaValidator;

public class CreateUsersWithListTest extends BaseTest {
    @Test(dataProvider = "json_parsing",groups = {"RegressionTesting","SmokeTesting"})
    public void createUserWithListTest(String data) {

        SoftAssert softAssert = new SoftAssert();
        String Id[]=data.split(",");
        Response response = CreateUsersWithListApi.createUsersWithList(Id[0] , Id[1], Id[2],200);
        System.out.println("Response JSON Body: " + response.getBody().asString());//print response body
        SchemaValidator.validateSchema(response, "api-response.json");
        JsonPath jsonPath = response.jsonPath();
        String message = jsonPath.getString("message");
        softAssert.assertEquals(message,"ok");
        softAssert.assertAll();

    }
    @Test(groups = {"RegressionTesting","NegativeTC"})
    public void createInvalidUserWithNoBody()
    {
        SoftAssert softAssert = new SoftAssert();
        Response response = CreateUsersWithListApi.createUsersWithListNoBody(405);
        System.out.println("Response JSON Body: " + response.getBody().asString());//print response body
        JsonPath jsonPath = response.jsonPath();
        softAssert.assertEquals(jsonPath.getString("message"),"no data");
        softAssert.assertAll();
    }

    @DataProvider(name="json_parsing")
    public String[] jsonReader() throws Exception
    {
        return readData("testdata/user-test-data.json", "ValidUserData", "UserId", "UserName", "UserPassword");
    }
}
