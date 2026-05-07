public class PasswordAnalyzer {

    public String evaluate(String password) {

        int score = 0;

        // Longueur du mot de passe
        if (password.length() >= 8) score++;
        if (password.length() >= 12) score++;

        // Présence de majuscules
        if (password.matches(".*[A-Z].*")) score++;

        // Présence de minuscules
        if (password.matches(".*[a-z].*")) score++;

        // Présence de chiffres
        if (password.matches(".*[0-9].*")) score++;

        // Présence de symboles
        if (password.matches(".*[!@#$%^&*()_+=<>?/].*")) score++;

        // Attribution du niveau de sécurité
        if (score <= 2) return "Très faible";
        if (score == 3) return "Faible";
        if (score == 4) return "Moyen";
        if (score == 5) return "Fort";
        return "Très fort";
    }
}