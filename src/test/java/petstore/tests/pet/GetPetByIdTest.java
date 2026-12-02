package petstore.tests.pet;

import petstore.base.BaseTest;
import petstore.api.pet.AddNewPetApi;
import petstore.api.pet.GetPetByIdApi;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import petstore.utils.SchemaValidator;
import petstore.utils.RetryUtils;

public class GetPetByIdTest extends BaseTest {

    @Test(dataProvider = "json_parsing",groups = {"RegressionTesting","SmokeTesting"})
    public void getPetIdTestSuccessfully(String data)
    {
        SoftAssert softAssert=new SoftAssert();
        String Id[]=data.split(",");
        Response response= AddNewPetApi.addPet(Id[0] , Id[1], Id[2],200);
        response.prettyPrint();
        JsonPath jsonPath = response.jsonPath();
        String PetId = jsonPath.getString("id");
        System.out.println("PetId:  "+ PetId);

        Response response2= RetryUtils.retry(() -> GetPetByIdApi.getPetById(PetId, 200));
        SchemaValidator.validateSchema(response2, "pet.json");
        softAssert.assertEquals(response2.jsonPath().getString("id"),PetId);
        softAssert.assertAll();
    }

    @Test(groups = {"NegativeTC","RegressionTesting"})
    public void getNonExistingPetTest()
    {
        SoftAssert softAssert=new SoftAssert();
        Response response= GetPetByIdApi.getPetById("99999999999", 404);
        System.out.println("Response JSON Body: " + response.getBody().asString());//print response body
        softAssert.assertEquals(response.jsonPath().getString("message"),"Pet not found");
        softAssert.assertAll();
    }

    @DataProvider(name="json_parsing")
    public String[] jsonReader() throws Exception
    {
        return readData("testdata/pet-test-data.json", "AddPetData", "GeneralId", "CategoryId", "TagsId");
    }

}
