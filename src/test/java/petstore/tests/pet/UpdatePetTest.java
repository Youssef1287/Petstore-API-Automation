package petstore.tests.pet;

import petstore.base.BaseTest;
import petstore.api.pet.AddNewPetApi;
import io.restassured.response.Response;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import petstore.utils.SchemaValidator;
import petstore.utils.RetryUtils;
import petstore.api.pet.UpdatePetApi;
import petstore.api.pet.GetPetByIdApi;

public class UpdatePetTest extends BaseTest {

        @Test(dataProvider = "json_parsing",groups = {"RegressionTesting","SmokeTesting"})
        public void updatePetSuccessfully(String data) {

            SoftAssert softAssert = new SoftAssert();
            String Id[] = data.split(",");
            Response response = AddNewPetApi.addPet(Id[0], Id[1], Id[2], 200);
            softAssert.assertEquals(response.jsonPath().getString("id"), Id[0]);

            Response response2 = UpdatePetApi.updatePet(Id[0], Id[1], Id[2], "doggie_updated", "sold", 200);
            System.out.println("Response JSON Body: " + response2.getBody().asString());//print response body
            SchemaValidator.validateSchema(response2, "pet.json");
            softAssert.assertEquals(response2.jsonPath().getString("name"), "doggie_updated");
            softAssert.assertEquals(response2.jsonPath().getString("status"), "sold");

            //the update must be persisted
            Response response3 = RetryUtils.retry(() -> GetPetByIdApi.getPetById(Id[0], 200),
                    r -> "doggie_updated".equals(r.jsonPath().getString("name")));
            softAssert.assertEquals(response3.jsonPath().getString("name"), "doggie_updated");
            softAssert.assertEquals(response3.jsonPath().getString("status"), "sold");

            softAssert.assertAll();
        }

    @DataProvider(name="json_parsing")
    public String[] jsonReader() throws Exception
    {
        return readData("testdata/pet-test-data.json", "UpdatePetData", "GeneralId", "CategoryId", "TagsId");
    }
}

