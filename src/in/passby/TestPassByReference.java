package in.passby;

import java.awt.*;

public class TestPassByReference {
    public static void main(String[] args) {
        Point point = new Point(4,8);
        System.out.println("Point : " + point);
        move(point);
        System.out.println("Point: " + point);
    }

    public static void move(Point p){
        p.x++;
        p.y++;
        System.out.println(p);
    }
    public static class point{
        int x ;
         int y;

        public point(int x, int y) {
            this.x = x;
            this.y = y;
        }

        @Override
        public String toString() {
            return "point{" +
                    "x=" + x +
                    ", y=" + y +
                    '}';
        }
    }
}
