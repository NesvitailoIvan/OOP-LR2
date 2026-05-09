package lr4;

public abstract class WritingTool {

    protected double remaining;

    public WritingTool() {
        this.remaining = 100.0;
    }

    public WritingTool(double remaining) {
        this.remaining = remaining;
    }

    public double getRemaining() {
        return remaining;
    }

    public void setRemaining(double remaining) {
        this.remaining = remaining;
    }

    public abstract StringBuilder write(StringBuilder text, String input);

    public void erase(StringBuilder text) {
        if (text.length() > 0) {
            text.deleteCharAt(text.length() - 1);
        }
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + " остаток: " + remaining + "%";
    }
}