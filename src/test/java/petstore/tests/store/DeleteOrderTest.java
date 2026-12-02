package petstore.tests.store;

import petstore.base.BaseTest;
import petstore.api.store.DeleteOrderApi;
import petstore.api.store.PlaceOrderForPetApi;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import petstore.utils.SchemaValidator;
import petstore.utils.RetryUtils;
import petstore.api.store.GetOrderByIdApi;

public class DeleteOrderTest extends BaseTest {

    @Test(dataProvider = "json_parsing",groups = {"RegressionTesting","SmokeTesting"})
    public void deleteOrderTest(String data){
        SoftAssert softAssert = new SoftAssert();
        String Id[]=data.split(",");
        Response response = PlaceOrderForPetApi.placeOrder(Id[0] , Id[1], Id[2],200);
        System.out.println("Response JSON Body: " + response.getBody().asString());//print response body
        JsonPath jsonPath = response.jsonPath();
        String OrderId = jsonPath.getString("id");
        System.out.println("OrderId:  "+ OrderId);
        softAssert.assertEquals(jsonPath.getString("id"),Id[0]);

        Response response2= DeleteOrderApi.deleteOrder(OrderId,200);
        System.out.println("Response2 JSON Body: " + response2.getBody().asString());
        SchemaValidator.validateSchema(response2, "api-response.json");

        //the order must be gone after the delete
        Response response3= RetryUtils.retry(() -> GetOrderByIdApi.getOrderById(OrderId,404));
        softAssert.assertEquals(response3.jsonPath().getString("message"), "Order not found");

        softAssert.assertAll();
    }

    @Test(groups = {"RegressionTesting","NegativeTC"})
    public void deleteNonExistingOrderTest() {
        SoftAssert softAssert= new SoftAssert();
        Response response2 = DeleteOrderApi.deleteOrder("1234568",404);
        JsonPath jsonPath= response2.jsonPath();
        System.out.println("Response JSON Body: " + response2.getBody().asString());//print response body
        softAssert.assertEquals(jsonPath.getString("message"), "Order Not Found");
        softAssert.assertAll();
    }
    @Test(groups = {"RegressionTesting","NegativeTC"})
    public void deleteOrderWithInvalidIdTest() {
    SoftAssert softAssert= new SoftAssert();
    Response response2 = DeleteOrderApi.deleteOrder("dc",404);
    System.out.println("Response JSON Body: " + response2.getBody().asString());//print response body
    softAssert.assertTrue(response2.jsonPath().getString("message").contains("java.lang.NumberFormatException"), "Message does not contain the expected exception");
    softAssert.assertAll();
}

    @DataProvider(name="json_parsing")
    public String[] jsonReader() throws Exception
    {
        return readData("testdata/store-test-data.json", "Order2Data", "OrderId", "PetId", "Quantity");
    }
}
