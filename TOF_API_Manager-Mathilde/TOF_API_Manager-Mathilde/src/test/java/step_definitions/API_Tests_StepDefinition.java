package step_definitions;

import io.cucumber.java.en.Given;
import io.restassured.response.Response;
import utils.ApiRestClasses.ApiUtil;
import utils.WriteToFile.writeToFile;

import java.io.IOException;

import static org.junit.Assert.*;

public class API_Tests_StepDefinition {

    @Given("Je lance un {string} vers l'API {string} avec le prompt {string} et le format de sortie {string}")
    public Response jeLanceUnVersLAPIAvecLePromptEtLeFormatDeSortie(String Commande, String APIName, String Prompt, String FormatSortie) throws IOException {
        System.out.println("Commande = " + Commande);
        System.out.println("APIName = " + APIName);
        System.out.println("Prompt = " + Prompt);
        System.out.println("FormatSortie = " + FormatSortie);


        if(Commande.equalsIgnoreCase("post")){
            if(APIName.equalsIgnoreCase("StabilityAI")){
                String Website_BASEURI = "https://api.stability.ai/";
                String Website_API_EndPoint = "v2beta/stable-image/generate/core";
                Response response = ApiUtil.LaunchPostCalltoURI(Website_BASEURI, Website_API_EndPoint,Prompt, FormatSortie);
                writeToFile.WriteToFileInTargetPath(response.getBody().asPrettyString());
                return response;
            }
        }
        if(Commande.equalsIgnoreCase("get")){
            System.out.println("la commande "+ Commande + " n'est pas encore écrite dans le code.");
        }
        else{
            assertNotNull("APIName est null!!!!!", APIName);
            assertEquals("APIName n'est pas " + APIName + " !!!!!!!!!!!!", "GoogleAI", APIName);
            assertEquals("La commande suivante: " + Commande.toLowerCase() + " n'existe pas tu l'as sortie d'où??? ", "post", Commande.toLowerCase());
        }

        return null;
    }
}