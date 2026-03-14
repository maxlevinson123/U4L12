import java.util.ArrayList;
public class Rectangle {
    int width,length,xpos,ypos;
    public Rectangle(int width, int length, int xpos, int ypos) {
        this.width=width;
        this.length=length;
        this.xpos=xpos;
        this.ypos=ypos;
    }
    public int[][] getCorners(Rectangle rect){
        int[][] corners = new int[4][2];
        corners[0][0] = xpos;
        corners[0][1] = ypos;
        corners[1][0] = xpos+length;
        corners[1][1] = ypos;
        corners[2][0] = xpos;
        corners[2][1] = ypos-width;
        corners[3][0] = xpos+length;
        corners[3][1] = ypos-width;
        return corners;
    }
    public int[] xRange(Rectangle r){
        int[] range = new int[2];
        range[0] = xpos;
        range[1] = xpos+length;
        return range;
    }
    public int[] yRange(Rectangle r){
        int[] range = new int[2];
        range[1] = ypos;
        range[0] = ypos-width;
        return range;
    }
    public int howManyOverlap(ArrayList<Rectangle> rects){
        int count = 0;
        boolean inXRange=false;
        boolean inYRange=false;
        for (Rectangle r : rects) {
            if (this.xRange(this)[0] <= r.xRange(r)[1] && this.xRange(this)[1] >= r.xRange(r)[0]) inXRange = true;
            if (this.yRange(this)[0] <= r.yRange(r)[1] && this.yRange(this)[1] >= r.yRange(r)[0]) inYRange = true;
            if (inXRange && inYRange) count++;
            inXRange = false;
            inYRange = false;
        }
        return count;
    }
}