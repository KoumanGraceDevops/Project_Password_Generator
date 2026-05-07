public class PasswordConfig {
    int length;
    boolean useUpper;
    boolean useLower;
    boolean useDigits;
    boolean useSymbols;

    public PasswordConfig(int length, boolean useUpper, boolean useLower,
                          boolean useDigits, boolean useSymbols) {
        this.length = length;
        this.useUpper = useUpper;
        this.useLower = useLower;
        this.useDigits = useDigits;
        this.useSymbols = useSymbols;
    }
}