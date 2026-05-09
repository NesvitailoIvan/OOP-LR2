package lr4;

public class Pencil extends WritingTool {

    private int symbolsWritten = 0;

    public Pencil() {
        super();
    }

    public Pencil(double remaining) {
        super(remaining);
    }

    @Override
    public StringBuilder write(StringBuilder text, String input) {
        for (char c : input.toCharArray()) {
            if (remaining >= 0.95) {
                text.append(c);
                remaining -= 0.95;
                symbolsWritten++;

                if (symbolsWritten == 20) {
                    remaining -= 3.0;
                    symbolsWritten = 0;
                }
            }
        }
        return text;
    }
}
