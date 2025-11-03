package cucumber_setup;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

import utils.WebDriverManagement.WebDriverManager;

import java.util.Collection;
import java.util.Collections;

public class CucumberHooks {
    
    @Before
    public static void Setup(Scenario scenario) {
        System.out.println("--- LE HOOK BEFORE SE LANCE! ----");
        Collection<String> Tags = scenario.getSourceTagNames();
        Collection<String> lowercaseCollectionTags = new java.util.ArrayList<>(Collections.singleton(Tags.stream()
                .map(String::toLowerCase)
                .toString()));
        for (String tag : Tags) {
            lowercaseCollectionTags.add(tag.toLowerCase());
        }
        System.out.println("Tags dans le scenario = " + Tags);

         if(lowercaseCollectionTags.contains("@firefox")) {
             System.out.println("Le Driver choisi est Firefox.");
             WebDriverManager.initializeDriver("Firefox");
        } else if(lowercaseCollectionTags.contains("@chrome")) {
             System.out.println("Le Driver choisi est Chrome.");
             WebDriverManager.initializeDriver("Chrome");
         } else if (lowercaseCollectionTags.contains("@edge")) {
             System.out.println("Le Driver choisi est Edge.");
             WebDriverManager.initializeDriver("Edge");
         }
    }

    @After
    public void AtfterLaunch(Scenario scenario) {
        System.out.println("--- LE HOOK AFTER SE LANCE! ----");
        WebDriverManager.quitDriver(scenario);
    }
}