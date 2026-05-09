package lr4;

public class Pen extends WritingTool {

    public Pen() {
        super();
    }

    public Pen(double remaining) {
        super(remaining);
    }

    @Override
    public StringBuilder write(StringBuilder text, String input) {
        for (char c : input.toCharArray()) {
            if (remaining >= 1.15) {
                text.append(c);
                remaining -= 1.15;
            }
        }
        return text;
    }
}
