package utils.EnvReader;

import io.github.cdimascio.dotenv.Dotenv;

public class TokenManager {
    public static String getStabilityAIToken() {
        Dotenv dotenv = Dotenv.load(); // Charge le fichier .env
        return dotenv.get("Stability_AI_TOKEN"); // Récupère la valeur associée à la clé Stability_AI_TOKEN
    }
}