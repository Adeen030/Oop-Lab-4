import java.util.Scanner;
class Distance{
    private int feet;
    private int inches;

    public Distance() {
        this.feet = 0;
        this.inches = 0;
    }

    public Distance(int feet, int inches) {
        this.feet = feet;
        this.inches = inches;
    }

    void setFeet(int f){
        this.feet = f;
    }

    int getFeet(){
        return this.feet;
    }

    void setInches(int i){
        this.inches = i;
    }

    int getInches(){
        return this.inches;
    }

    Distance add(Distance d1){
        Distance d2 = new Distance((d1.feet + this.feet), (d1.inches + this.inches));

        return d2;
    }

    void display(){
        System.out.println("Feet : " + this.feet);

        System.out.println("Inches : " + this.inches);
    }
}
public class GradedTask1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Distance d1 = new Distance();
        System.out.println("Enter feet for distance 1 : ");
        int f = sc.nextInt();
        d1.setFeet(f);

        System.out.println("Enter inches for distance 1 : ");
        int i = sc.nextInt();
        d1.setInches(i);

        System.out.println("Distance 1 : \n Feet : " + d1.getFeet() + " Inches : " + d1.getInches());

        Distance d2 = new Distance();
        System.out.println("Enter feet for distance 2 : ");
        f = sc.nextInt();
        d2.setFeet(f);

        System.out.println("Enter inches for distance 2 : ");
        i = sc.nextInt();
        d2.setInches(i);

        System.out.println("Distance 2 : \n Feet : " + d2.getFeet() + " Inches : " + d2.getInches());

        Distance d3 = new Distance();

        d3 = d1.add(d2);

        d3.display();

    }   
}
