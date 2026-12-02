package petstore.tests.e2e;

import petstore.utils.RetryUtils;
import petstore.utils.SchemaValidator;
import petstore.api.pet.AddNewPetApi;
import petstore.api.pet.DeletePetApi;
import petstore.api.pet.GetPetByIdApi;
import petstore.api.store.DeleteOrderApi;
import petstore.api.store.GetOrderByIdApi;
import petstore.api.store.PlaceOrderForPetApi;
import petstore.api.user.CreateUserApi;
import petstore.api.user.DeleteUserApi;
import petstore.api.user.GetUserByUsernameApi;
import petstore.api.user.LoginUserApi;
import petstore.api.user.LogoutUserApi;
import io.restassured.response.Response;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.testng.annotations.*;
import org.testng.asserts.SoftAssert;

import java.util.logging.Level;
import java.util.logging.Logger;

public class PetstoreE2ETest {

    @Test(groups ={ "RegressionTesting","SmokeTesting"})
    public void e2eTest() throws Exception {
    Logger logger= Logger.getLogger(PetstoreE2ETest.class.getName());
    logger.setLevel(Level.INFO);// we will get a clear view of the test flow and important events that occur during the test execution.

    String UserId="";
    String UserName="";
    String UserPassword="";

    String GeneralId="";
    String CategoryId="";
    String TagsId="";

    String OrderId="";
    String PetId="";
    String Quantity="";
    //parsing the file
    JSONParser jsonParser= new JSONParser();
    java.io.InputStream stream=PetstoreE2ETest.class.getClassLoader().getResourceAsStream("testdata/e2e-test-data.json");
    if(stream==null) throw new IllegalArgumentException("Test data file not found on classpath: testdata/e2e-test-data.json");
    java.io.Reader reader=new java.io.InputStreamReader(stream, java.nio.charset.StandardCharsets.UTF_8);
    Object obj=jsonParser.parse(reader);
    JSONObject jsonObject= (JSONObject) obj;//will hold all data readed

    JSONArray arrayAddPet=(JSONArray) jsonObject.get("AddPetData");
    for(int i=0;i<arrayAddPet.size();i++) {
        JSONObject users = (JSONObject) arrayAddPet.get(i);
         GeneralId = (String) users.get("GeneralId");
         CategoryId = (String) users.get("CategoryId");
         TagsId = (String) users.get("TagsId");
    }

    JSONArray arrayCreateUser=(JSONArray) jsonObject.get("CreateUser");
    for(int i=0;i<arrayCreateUser.size();i++)
    {
        JSONObject users=(JSONObject) arrayCreateUser.get(i);
         UserId = (String) users.get("UserId");
         UserName = (String) users.get("UserName");
         UserPassword = (String) users.get("UserPassword");
    }

    JSONArray array = (JSONArray) jsonObject.get("PlaceOrderPetData");
    for (int i = 0; i < array.size(); i++) {
        JSONObject users = (JSONObject) array.get(i);
        OrderId = (String) users.get("OrderId");
        PetId = (String) users.get("PetId");
        Quantity = (String) users.get("Quantity");
    }

    //final copies, needed inside the retry lambdas
    final String AddedPetId = GeneralId;
    final String CreatedUserName = UserName;
    final String PlacedOrderId = OrderId;

        SoftAssert softAssert=new SoftAssert();

        logger.info("AddNewPet");
        Response response1= AddNewPetApi.addPet(GeneralId, CategoryId, TagsId,200);
        SchemaValidator.validateSchema(response1, "pet.json");
        softAssert.assertEquals(response1.jsonPath().getString("id"),GeneralId);

        logger.info("getpetbyid");
        Response response2= RetryUtils.retry(() -> GetPetByIdApi.getPetById(AddedPetId, 200));
        SchemaValidator.validateSchema(response2, "pet.json");
        softAssert.assertEquals(response2.jsonPath().getString("id"),GeneralId);

        logger.info("createuser");
        Response response3 = CreateUserApi.createUser(UserId, UserName,UserPassword, 200);
        System.out.println("Response JSON Body3: " + response3.getBody().asString());//print response body
        SchemaValidator.validateSchema(response3, "api-response.json");
        softAssert.assertEquals( response3.jsonPath().getString("message"),UserId);

        logger.info("GetUserbyUsername");
        Response response4= RetryUtils.retry(() -> GetUserByUsernameApi.getUserByUsername(CreatedUserName,200));
        System.out.println("Response JSON Body4: " + response4.getBody().asString());//print response body
        SchemaValidator.validateSchema(response4, "user.json");
        softAssert.assertEquals(response4.jsonPath().getString("id"),UserId);
        softAssert.assertEquals(response4.jsonPath().getString("username"),UserName);
        softAssert.assertEquals(response4.jsonPath().getString("password"),UserPassword);

        logger.info("loginUser");
        Response response5 = LoginUserApi.loginNewUser(UserName, UserPassword,200);
        System.out.println("Response JSON Body5: " + response5.getBody().asString());//print response body
        SchemaValidator.validateSchema(response5, "api-response.json");
        softAssert.assertEquals(response5.jsonPath().getString("message").startsWith("logged in user session:"), true);

        logger.info("PlaceAnOrderForPet");
        Response response6 = PlaceOrderForPetApi.placeOrder(OrderId , PetId, Quantity,200);
        System.out.println("Response JSON Body6: " + response6.getBody().asString());//print response body
        SchemaValidator.validateSchema(response6, "order.json");
        softAssert.assertEquals(response6.jsonPath().getString("id"),OrderId);

        logger.info("GetOrder");
        Response response7= RetryUtils.retry(() -> GetOrderByIdApi.getOrderById(PlacedOrderId,200));
        System.out.println("Response JSON Body7: " + response7.getBody().asString());
        SchemaValidator.validateSchema(response7, "order.json");
        softAssert.assertEquals(response7.jsonPath().getString("id"),OrderId);
        softAssert.assertEquals(response7.jsonPath().getString("petId"),PetId);

        logger.info("LogoutUser");
        Response response8 = LogoutUserApi.logoutUser(200);
        System.out.println("Response JSON Body8: " + response8.getBody().asString());//print response body
        SchemaValidator.validateSchema(response8, "api-response.json");
        softAssert.assertEquals(response8.jsonPath().getString("message"), "ok");

        //cleanup: delete everything the scenario created
        logger.info("Cleanup");
        RetryUtils.retry(() -> DeleteOrderApi.deleteOrder(PlacedOrderId,200));
        RetryUtils.retry(() -> DeletePetApi.deletePet(AddedPetId,200));
        RetryUtils.retry(() -> DeleteUserApi.deleteUser(CreatedUserName,200));

        softAssert.assertAll();
    }

}
