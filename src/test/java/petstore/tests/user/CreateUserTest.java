package petstore.tests.user;

import petstore.base.BaseTest;
import petstore.api.user.CreateUserApi;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import petstore.utils.SchemaValidator;

public class CreateUserTest extends BaseTest {

    @Test(dataProvider = "json_parsing",groups = {"RegressionTesting","SmokeTesting"})
    public void createUserTest(String data) {

        SoftAssert softAssert = new SoftAssert();
        String Id[]=data.split(",");
        Response response = CreateUserApi.createUser(Id[0], Id[1], Id[2], 200);
        System.out.println("Response JSON Body: " + response.getBody().asString());//print response body
        SchemaValidator.validateSchema(response, "api-response.json");
        JsonPath jsonPath = response.jsonPath();
        softAssert.assertEquals( jsonPath.getString("message"),Id[0]);
        softAssert.assertAll();

    }

    @DataProvider(name="json_parsing")
    public String[] jsonReader() throws Exception
    {
        return readData("testdata/user-test-data.json", "CreateUserData", "UserId", "UserName", "UserPassword");
    }
}
