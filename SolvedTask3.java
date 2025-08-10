import java.util.Scanner;
class Point{
    private int x;
    private int y;

    public Point() {
        this.x = 5;
        this.y = 6;
    }

    public Point(int x, int y) {
        this.x = x;
        this.y = y;
    }

    void setX(int x){
        this.x = x;
    }


    void setY(int y){
        this.y = y;
    }

    Point movePoint(Point p1, Point p2){
        Point p3 = new Point((this.x + p1.x + p2.x), (this.y + p1.y + p2.y));

        return p3;
    }

    void show(){
        System.out.println("X : " + this.x);

        System.out.println("Y : " + this.y);
    }
}

public class SolvedTask3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Point p1 = new Point();
        System.out.println("Enter value for x : ");
        int x = sc.nextInt();
        p1.setX(x);

        System.out.println("Enter value for y : ");
        int y = sc.nextInt();
        p1.setY(y);

        Point p2 = new Point();
        System.out.println("Enter x for point 2 : ");
        x = sc.nextInt();
        p2.setX(x);

        System.out.println("Enter y for point 2 : ");
        y = sc.nextInt();
        p2.setY(y);

        Point p3 = new Point();

        Point p4 = new Point();

        p4 = p1.movePoint(p2, p3);

        p4.show();
    }
}
