package lr4;

import java.util.Arrays;
import java.util.Comparator;
import java.util.Random;

public class Main {

    public static void main(String[] args) {

        WritingTool[] tools = new WritingTool[10];
        Random random = new Random();

        for (int i = 0; i < tools.length; i++) {
            int type = random.nextInt(3);

            switch (type) {
                case 0:
                    tools[i] = new Pen();
                    break;
                case 1:
                    tools[i] = new Pencil();
                    break;
                case 2:
                    tools[i] = new Marker();
                    break;
            }
        }

        StringBuilder sb = new StringBuilder();

        String[] texts = {"abc", "test", "java", "code", "hello"};

        for (int i = 0; i < 10; i++) {
            WritingTool tool = tools[random.nextInt(tools.length)];
            String text = texts[random.nextInt(texts.length)];

            tool.write(sb, text);
            tool.erase(sb);
        }

        Arrays.sort(tools, Comparator.comparingDouble(WritingTool::getRemaining));

        System.out.println("Final text: " + sb);

        for (WritingTool tool : tools) {
            System.out.println(tool);
        }
    }
}
