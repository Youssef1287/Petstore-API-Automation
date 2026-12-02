package petstore.tests.pet;

import petstore.base.BaseTest;
import petstore.api.pet.AddNewPetApi;
import petstore.api.pet.UpdatePetUsingFormApi;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import petstore.utils.SchemaValidator;
import petstore.utils.RetryUtils;
import petstore.api.pet.GetPetByIdApi;

public class UpdatePetUsingFormTest extends BaseTest {
    @Test(dataProvider = "json_parsing",groups = {"RegressionTesting","SmokeTesting"})
    public void updateUsingForm(String data) {
        SoftAssert softAssert = new SoftAssert();
            String Id[]=data.split(",");
            Response response= AddNewPetApi.addPet(Id[0] , Id[1], Id[2],200);
            response.prettyPrint();
            JsonPath jsonPath = response.jsonPath();
            String PetId = jsonPath.getString("id");
        System.out.println("Response JSON Body: " + response.getBody().asString());//print response body

        Response response2 = UpdatePetUsingFormApi.updatePetUsingForm(PetId,200);
        System.out.println("Response JSON Body: " + response2.getBody().asString());//print response body
        JsonPath jsonPath2 = response2.jsonPath();
        softAssert.assertEquals(jsonPath2.getString("message"), PetId);
        SchemaValidator.validateSchema(response2, "api-response.json");

        //the form update must be persisted
        Response response3 = RetryUtils.retry(() -> GetPetByIdApi.getPetById(PetId,200),
                r -> "dog".equals(r.jsonPath().getString("name")));
        softAssert.assertEquals(response3.jsonPath().getString("name"), "dog");
        softAssert.assertEquals(response3.jsonPath().getString("status"), "available");
        softAssert.assertAll();
    }

    @DataProvider(name="json_parsing")
    public String[] jsonReader() throws Exception
    {
        return readData("testdata/pet-test-data.json", "AddPetData", "GeneralId", "CategoryId", "TagsId");
    }
}
