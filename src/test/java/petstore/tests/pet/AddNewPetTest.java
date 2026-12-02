package petstore.tests.pet;

import petstore.base.BaseTest;
import petstore.api.pet.AddNewPetApi;
import io.restassured.response.Response;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import petstore.utils.SchemaValidator;

public class AddNewPetTest extends BaseTest {
    @Test(dataProvider = "json_parsing",groups = {"RegressionTesting","SmokeTesting"})
    public void addPetSuccessfully(String data)
    {

            SoftAssert softAssert=new SoftAssert();
            String Id[]=data.split(",");
            Response response= AddNewPetApi.addPet(Id[0] , Id[1], Id[2],200);
            SchemaValidator.validateSchema(response, "pet.json");
            softAssert.assertEquals(response.jsonPath().getString("id"),Id[0]);
            softAssert.assertAll();
    }

    //the API overwrites a pet that already exists, so adding the same id twice is accepted (200)
    @Test(dataProvider = "json_parsing",groups = {"RegressionTesting"})
    public void addingPetWithUsedId(String data)
    {
        SoftAssert softAssert=new SoftAssert();
        String Id[]=data.split(",");
        Response response= AddNewPetApi.addPet(Id[0] , Id[1], Id[2],200);
        softAssert.assertEquals(response.jsonPath().getString("id"),Id[0]);

        Response response2= AddNewPetApi.addPet(Id[0] , Id[1], Id[2],200);
        SchemaValidator.validateSchema(response2, "pet.json");
        softAssert.assertEquals(response2.jsonPath().getString("id"),Id[0]);

        softAssert.assertAll();
    }

    @Test(groups = {"RegressionTesting","NegativeTC"})
    public void addPetWithInvalidIdTest()
    {
        SoftAssert softAssert=new SoftAssert();
        Response response= AddNewPetApi.addPetWithInvalidId("invalid_id");
        System.out.println("Response JSON Body: " + response.getBody().asString());//print response body
        int code = response.statusCode();
        softAssert.assertTrue(code == 400 || code == 405 || code == 500, "Unexpected status code: " + code);
        softAssert.assertFalse(response.getBody().asString().isEmpty(), "Error body is empty");
        softAssert.assertAll();
    }

    @DataProvider(name="json_parsing")
    public String[] jsonReader() throws Exception
    {
        return readData("testdata/pet-test-data.json", "AddPetData", "GeneralId", "CategoryId", "TagsId");
    }

}
