import java.util.Random;

public class PasswordGenerator {

    private static final String UPPER = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private static final String LOWER = "abcdefghijklmnopqrstuvwxyz";
    private static final String DIGITS = "0123456789";
    private static final String SYMBOLS = "!@#$%^&*()-_=+<>?";

    public String generate(PasswordConfig config) {

        StringBuilder chars = new StringBuilder();

        if (config.useUpper) chars.append(UPPER);
        if (config.useLower) chars.append(LOWER);
        if (config.useDigits) chars.append(DIGITS);
        if (config.useSymbols) chars.append(SYMBOLS);

        Random random = new Random();
        StringBuilder password = new StringBuilder();

        for (int i = 0; i < config.length; i++) {
            int index = random.nextInt(chars.length());
            password.append(chars.charAt(index));
        }

        return password.toString();
    }
}
