package petstore.tests.store;

import petstore.base.BaseTest;
import petstore.api.store.PlaceOrderForPetApi;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import petstore.utils.SchemaValidator;

public class PlaceOrderForPetTest extends BaseTest {
    @Test(dataProvider = "json_parsing",groups = {"RegressionTesting","SmokeTesting"})
    public void placeOrderForPetTest(String data){
        SoftAssert softAssert = new SoftAssert();
        String Id[]=data.split(",");
        Response response = PlaceOrderForPetApi.placeOrder(Id[0] , Id[1], Id[2],200);
        System.out.println("Response JSON Body: " + response.getBody().asString());//print response body
        SchemaValidator.validateSchema(response, "order.json");
        JsonPath jsonPath = response.jsonPath();
        softAssert.assertEquals(jsonPath.getString("id"),Id[0]);
        softAssert.assertAll();
    }

    //the pet id 99999999 does not exist: this documents that the API still accepts the order (200)
    @Test(dataProvider = "json_parsing",groups = {"NegativeTC","RegressionTesting"})
    public void placeOrderForNonExistingPetTest(String data){
        SoftAssert softAssert = new SoftAssert();
        String Id[]=data.split(",");
        Response response = PlaceOrderForPetApi.placeOrder(Id[0] , "99999999", Id[2],200);
        System.out.println("Response JSON Body: " + response.getBody().asString());//print response body
        SchemaValidator.validateSchema(response, "order.json");
        JsonPath jsonPath = response.jsonPath();
        softAssert.assertEquals(jsonPath.getString("id"),Id[0]);
        softAssert.assertEquals(jsonPath.getString("petId"),"99999999");
        softAssert.assertAll();
    }

    @Test(groups = {"NegativeTC","RegressionTesting"})
    public void placeOrderWithInvalidBodyTest(){
        SoftAssert softAssert = new SoftAssert();
        Response response = PlaceOrderForPetApi.placeOrderWithInvalidBody();
        System.out.println("Response JSON Body: " + response.getBody().asString());//print response body
        int code = response.statusCode();
        softAssert.assertTrue(code == 400 || code == 500, "Unexpected status code: " + code);
        softAssert.assertFalse(response.getBody().asString().isEmpty(), "Error body is empty");
        softAssert.assertAll();
    }

    @DataProvider(name="json_parsing")
    public String[] jsonReader() throws Exception
    {
        return readData("testdata/store-test-data.json", "OrderData", "OrderId", "PetId", "Quantity");
    }
}
