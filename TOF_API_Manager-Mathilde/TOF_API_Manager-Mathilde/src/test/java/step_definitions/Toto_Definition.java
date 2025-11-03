
package step_definitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import PageObjectModel.PageNavigator;
import utils.WebDriverManagement.WebDriverManager;

public class Toto_Definition {
    WebDriver driver = WebDriverManager.getDriver();

    @Given("je suis sur la page {string}")
    public void jouvreLaPageDacueil(String nomDePage){
        String PageName = nomDePage.toLowerCase();
        driver.get(PageNavigator.getPageURL(PageName));
        System.out.println("L'url actuelle est : " + driver.getCurrentUrl());
    }
    @When("je saisis {string} dans le champs {string}")
    public void jeSaisisLeNomDUtilisateur(String valeurAsaisir, String nomDeChamps) {
        if ( nomDeChamps.equalsIgnoreCase("Email")){
            driver.findElement(By.id("username")).sendKeys(valeurAsaisir);
        } else if (nomDeChamps.equalsIgnoreCase("Password")) {
            driver.findElement(By.id("password")).sendKeys(valeurAsaisir);
        }
    }

    @When("je clique sur le bouton Se connecter")
    public void jeCliqueSurLeBoutonSeConnecter() {
        driver.findElement(By.xpath("//button[@value='Se connecter']")).click();
    }

    @Then("je retrouve le panneau de la navigation")
    public void jeRetrouveLePanneauDeLaNavigation() {
        Assert.assertTrue(driver.findElement(By.className("woocommerce-MyAccount-navigation")).isDisplayed());
    }
}