import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        Rectangle r = new Rectangle(10, 20, 10, 15);

        ArrayList<Rectangle> rects = new ArrayList<>();
        for (int i = 0; i < 1000000; i++) {
            int x = (int)(Math.random() * 51);
            int y = (int)(Math.random() * 51);
            int length = (int)(Math.random() * 41) + 10;
            int width = (int)(Math.random() * 6) + 5;
            rects.add(new Rectangle(width, length, x, y));
        }

        int n = r.howManyOverlap(rects);
        double p = Math.round((n / 1000000.0) * 1000) / 10.0;
        System.out.println(p);
    }
}