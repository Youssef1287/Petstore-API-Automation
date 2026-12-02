package petstore.tests.store;

import petstore.base.BaseTest;
import petstore.api.store.GetOrderByIdApi;
import petstore.api.store.PlaceOrderForPetApi;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import petstore.utils.SchemaValidator;
import petstore.utils.RetryUtils;

public class GetOrderByIdTest extends BaseTest {

    @Test(dataProvider = "json_parsing",groups = {"RegressionTesting","SmokeTesting"})
    public void getOrderByIdTest(String data) throws Exception{
        SoftAssert softAssert = new SoftAssert();
        String Id[]=data.split(",");
        Response response = PlaceOrderForPetApi.placeOrder(Id[0] , Id[1], Id[2],200);
        System.out.println("Response JSON Body: " + response.getBody().asString());//print response body
        JsonPath jsonPath = response.jsonPath();
        String OrderId = jsonPath.getString("id");
        System.out.println("OrderId:  "+ OrderId);
        softAssert.assertEquals(jsonPath.getString("id"),Id[0]);
        Response response2= RetryUtils.retry(() -> GetOrderByIdApi.getOrderById(OrderId,200));
        System.out.println("Response2 JSON Body: " + response2.getBody().asString());
        SchemaValidator.validateSchema(response2, "order.json");
        softAssert.assertEquals(response2.jsonPath().getString("id"),OrderId);
        softAssert.assertEquals(response2.jsonPath().getString("petId"),Id[1]);
        softAssert.assertAll();
    }

    @Test(groups = {"NegativeTC","RegressionTesting"})
    public void gettingNonExistingOrder()
    {
        SoftAssert softAssert = new SoftAssert();
        Response response2= GetOrderByIdApi.getOrderById("5015",404);
        JsonPath jsonPath = response2.jsonPath();
        System.out.println("Response2 JSON Body: " + response2.getBody().asString());
        softAssert.assertEquals(jsonPath.getString("message"), "Order not found");
        softAssert.assertAll();
    }

    @DataProvider(name="json_parsing")
    public String[] jsonReader() throws Exception
    {
        return readData("testdata/store-test-data.json", "OrderData", "OrderId", "PetId", "Quantity");
    }
}
