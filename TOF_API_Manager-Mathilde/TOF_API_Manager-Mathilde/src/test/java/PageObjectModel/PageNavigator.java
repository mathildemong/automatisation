package PageObjectModel;

public class PageNavigator {
    public static String getPageURL(String nomDePage) {
        String Page_url = null;
        System.out.println("La valeur de nomDePage dans getPageUrl est " + nomDePage);
        if (nomDePage.equalsIgnoreCase("home")) {
            System.out.println("La Page Home n'est pas encore identifiée avec une URL dans les tests");
        } else if (nomDePage.equalsIgnoreCase("accueil")) {
            Page_url = "http://octotest.qa.testopsfactory.fr/";
// https://octotest.qa.testopsfactory.fr/mon-compte/
        } else if (nomDePage.equalsIgnoreCase("mon compte")) {
            Page_url = "https://octotest.qa.testopsfactory.fr/mon-compte/";
        }
        return Page_url;
    }
}