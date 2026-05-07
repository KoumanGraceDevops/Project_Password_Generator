public class BatchGenerator {

    public void generateMany(int count, PasswordGenerator generator, PasswordConfig config) {

        for (int i = 0; i < count; i++) {
            String password = generator.generate(config);
            System.out.println("Password " + (i + 1) + ": " + password);
        }
    }
}
