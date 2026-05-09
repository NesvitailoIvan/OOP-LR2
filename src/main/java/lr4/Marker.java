package lr4;

public class Marker extends WritingTool {

    private int symbolsWritten = 0;

    public Marker() {
        super();
    }

    public Marker(double remaining) {
        super(remaining);
    }

    @Override
    public StringBuilder write(StringBuilder text, String input) {
        for (char c : input.toCharArray()) {
            double cost;

            if (symbolsWritten < 20) {
                cost = 1.0;
            } else if (symbolsWritten < 40) {
                cost = 1.09;
            } else {
                cost = 1.21;
            }

            if (remaining >= cost) {
                text.append(c);
                remaining -= cost;
                symbolsWritten++;
            }
        }
        return text;
    }
}
