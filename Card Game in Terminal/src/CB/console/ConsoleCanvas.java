package CB.console;

import java.util.Arrays;

/**
 * Its work. don't touch, don't try to understand it if u can`t.
 */
public class ConsoleCanvas {

    char[][] values;

    public ConsoleCanvas(int w, int h) {
        values = new char[w][h];
        for (char[] value : values) {
            Arrays.fill(value, ' ');
        }
    }

    public void drawChar(int x, int y,char c) {
        values[x][y] = c;
    }

    public void drawString(int x, int y,String s) {
        for (int i = 0; i < s.length(); i++) {
            drawChar(x+i,y,s.charAt(i));
        }
    }

    public void drawLine(int x1, int y1, int x2, int y2,char c) {
        int dx = x2-x1;
        int dy = y2-y1;
        int steps = Math.max(Math.abs(dx), Math.abs(dy));
        double xInc = dx/(double)steps;
        double yInc = dy/(double)steps;
        for (int i = 0; i < steps; i++) {
            drawChar((int)(x1+i*xInc),(int)(y1+i*yInc),c);
        }
    }

    public void drawRect(int x1, int y1, int x2, int y2,char hc, char vc, char cc) {
        drawLine(x1,y1,x2,y1,hc);
        drawLine(x1,y2,x2,y2,hc);
        drawLine(x1,y1,x1,y2,vc);
        drawLine(x2,y1,x2,y2,vc);
        drawChar(x1,y1,cc);
        drawChar(x2,y1,cc);
        drawChar(x1,y2,cc);
        drawChar(x2,y2,cc);
    }


    public void drawCanvas(int x, int y, ConsoleCanvas canvas) {
        for (int i = 0; i < canvas.values.length; i++) {
            for (int j = 0; j < canvas.values[i].length; j++) {
                drawChar(x+i,y+j,canvas.values[i][j]);
            }
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (int y = 0; y < values[0].length; y++) {
            for (char[] value : values) {
                sb.append(value[y]);
            }
            sb.append("\n");
        }
        return sb.toString();
    }

    public void clear() {
        for (char[] value : values) {
            Arrays.fill(value, ' ');
        }
    }


}
