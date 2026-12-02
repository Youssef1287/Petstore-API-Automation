package petstore.tests.pet;

import petstore.api.pet.GetPetByStatusApi;
import petstore.utils.SchemaValidator;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import java.util.List;

public class GetPetByStatusTest {

    @Test(groups = {"RegressionTesting","SmokeTesting"})
    public void getStatusTest() {
        SoftAssert softAssert=new SoftAssert();
        Response response = GetPetByStatusApi.getPetsByStatus("available", 200);
        System.out.println("Response JSON Body: " + response.getBody().asString());//print response body
        SchemaValidator.validateSchema(response, "pet-list.json");
        JsonPath jsonPath=response.jsonPath();
        List<String> statuses = jsonPath.getList("status"); // Get the list of statuses
        softAssert.assertFalse(statuses.isEmpty(), "No pets returned");
        for (String status : statuses) {
            softAssert.assertEquals(status, "available", "Status is not 'available'");//loop on list
        }

        softAssert.assertAll();

    }

}
