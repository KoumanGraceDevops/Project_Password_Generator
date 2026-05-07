public class Main {

    public static void main(String[] args) {

        // Vérification des arguments CLI
        if (args.length < 6) {
            System.out.println("Usage:");
            System.out.println("java Main <length> <upper> <lower> <digits> <symbols> <count>");
            System.out.println("Exemple:");
            System.out.println("java Main 12 true true true true 5");
            return;
        }

        // Lecture des paramètres
        int length = Integer.parseInt(args[0]);
        boolean useUpper = Boolean.parseBoolean(args[1]);
        boolean useLower = Boolean.parseBoolean(args[2]);
        boolean useDigits = Boolean.parseBoolean(args[3]);
        boolean useSymbols = Boolean.parseBoolean(args[4]);
        int count = Integer.parseInt(args[5]);

        // Initialisation des classes
        PasswordConfig config = new PasswordConfig(length, useUpper, useLower, useDigits, useSymbols);
        PasswordGenerator generator = new PasswordGenerator();
        PasswordAnalyzer analyzer = new PasswordAnalyzer();

        System.out.println("===== PASSWORD GENERATOR =====");

        // Génération multiple (mode rafale)
        for (int i = 1; i <= count; i++) {

            String password = generator.generate(config);
            String strength = analyzer.evaluate(password);

            System.out.println("\nPassword " + i + ": " + password);
            System.out.println("Force: " + strength);
        }
    }
}