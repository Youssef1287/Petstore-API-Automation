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

public class GetPetByIdAfterDeleteTest extends BaseTest {
    @Test(dataProvider = "json_parsing",groups = {"RegressionTesting","SmokeTesting"})
    public void notDeletedPetTest(String data) throws Exception {
        SoftAssert softAssert = new SoftAssert();
        String Id[]=data.split(",");
        Response response= AddNewPetApi.addPet(Id[0] , Id[1], Id[2],200);
        response.prettyPrint();
        JsonPath jsonPath = response.jsonPath();
        String PetId = jsonPath.getString("id");
        System.out.println("Response JSON Body: " + response.getBody().asString());//print response body
        Response response2 = RetryUtils.retry(() -> GetPetByIdApi.getPetById(PetId,200));
        System.out.println("Response JSON Body: " + response2.getBody().asString());//print response body
        SchemaValidator.validateSchema(response2, "pet.json");
        JsonPath jsonPath2 = response2.jsonPath();
        softAssert.assertEquals(jsonPath2.getString("id"), PetId);
        softAssert.assertAll();

    }

    @DataProvider(name="json_parsing")
    public String[] jsonReader() throws Exception
    {
        return readData("testdata/pet-test-data.json", "AddPetData", "GeneralId", "CategoryId", "TagsId");
    }
}
