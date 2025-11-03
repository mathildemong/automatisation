package utils.ApiRestClasses;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import static io.restassured.RestAssured.*;

public class ApiUtil {

    public static Response LaunchPostCalltoURI(String baseURI, String apiEndpoint, String promptToAdd, String formatSortie) {
        // Reset base URI for this specific endpoint
        System.out.println("Base URI in LaunchPostCalltoURI = " + baseURI);
        System.out.println("Api Endpoint in LaunchPostCalltoURI = " + apiEndpoint);
        String myToken = null;
        if (baseURI.contains("stability.ai")) {
            myToken = utils.EnvReader.TokenManager.getStabilityAIToken();
        }

        RestAssured.baseURI = baseURI;
        return given()
                .header("Authorization", myToken)
                .header("accept", "application/json")
                .multiPart("prompt", promptToAdd)
                .multiPart("output_format", formatSortie)
                .when()
                .post(apiEndpoint)
                .then()
                .extract().response();
    }
}