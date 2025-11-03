public class Mon_Prenom {

    // Fonction pour comparer deux prénoms
    public static boolean ComparerPrenom(String prenom) {
        String prenomAttendu = "math";  // Le prénom attendu

        boolean resultat;

        if (prenom.equals(prenomAttendu)) {
            System.out.println("Le prénom correspond !");
            resultat = true;
        } else {
            System.out.println("Le prénom ne correspond pas.");
            resultat = false;
        }

        return resultat;
    }

    // Méthode main pour tester
    public static void main(String[] args) {
        String monPrenom = "math";  // Essaie aussi avec un autre prénom
        boolean resultat = ComparerPrenom(monPrenom);
        System.out.println("Résultat : " + resultat);
    }
}


