package petstore.tests.pet;

import petstore.base.BaseTest;
import petstore.api.pet.AddNewPetApi;
import petstore.api.pet.DeletePetApi;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import petstore.utils.SchemaValidator;
import petstore.utils.RetryUtils;
import petstore.api.pet.GetPetByIdApi;

public class DeletePetTest extends BaseTest {
    @Test(dataProvider = "json_parsing",groups = {"RegressionTesting","SmokeTesting"})
    public void deletePetTest(String data) throws Exception {
        SoftAssert softAssert = new SoftAssert();
        String Id[]=data.split(",");
        Response response= AddNewPetApi.addPet(Id[0] , Id[1], Id[2],200);
        response.prettyPrint();
        JsonPath jsonPath = response.jsonPath();
        String PetId = jsonPath.getString("id");
        System.out.println("Response JSON Body: " + response.getBody().asString());//print response body

        Response response2 = DeletePetApi.deletePet(PetId,200);
        System.out.println("Response JSON Body: " + response2.getBody().asString());//print response body
        SchemaValidator.validateSchema(response2, "api-response.json");
        JsonPath jsonPath2 = response2.jsonPath();
        softAssert.assertEquals(jsonPath2.getString("message"), PetId);

        //the pet must be gone after the delete
        Response response3 = RetryUtils.retry(() -> GetPetByIdApi.getPetById(PetId,404));
        softAssert.assertEquals(response3.jsonPath().getString("message"), "Pet not found");
        softAssert.assertAll();
    }
    @Test(groups = {"RegressionTesting","NegativeTC"})
    public void deleteNonExistingPetTest() {
       SoftAssert softAssert= new SoftAssert();
        Response response2 = DeletePetApi.deletePet("1234568",404);
        System.out.println("Response JSON Body: " + response2.getBody().asString());//print response body
        softAssert.assertTrue(response2.getBody().asString().isEmpty(), "Response body is not empty");
        softAssert.assertAll();
    }

    @Test(groups = {"NegativeTC","RegressionTesting"})
    public void deletePetWithInvalidIdTest() {
        SoftAssert softAssert= new SoftAssert();
        Response response2 = DeletePetApi.deletePet("abc",404);
        System.out.println("Response JSON Body: " + response2.getBody().asString());//print response body
        softAssert.assertTrue(response2.jsonPath().getString("message").contains("java.lang.NumberFormatException"), "Message does not contain the expected exception");
        softAssert.assertAll();
    }

    @DataProvider(name="json_parsing")
    public String[] jsonReader() throws Exception
    {
        return readData("testdata/pet-test-data.json", "AddPetData", "GeneralId", "CategoryId", "TagsId");
    }
}
