package petstore.tests.store;

import petstore.utils.SchemaValidator;
import petstore.api.store.GetInventoryApi;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class GetInventoryTest {

    @Test(groups = {"RegressionTesting","SmokeTesting"})
    public void getTest() {
        SoftAssert softAssert = new SoftAssert();
        Response response = GetInventoryApi.getInventory(200);
        System.out.println("Response JSON Body: " + response.getBody().asString());//print response body
        SchemaValidator.validateSchema(response, "inventory.json");
        JsonPath jsonPath = response.jsonPath();
        softAssert.assertNotNull(jsonPath.getInt("sold"));
        softAssert.assertAll();
    }
}
