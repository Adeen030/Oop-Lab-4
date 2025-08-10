import java.util.Scanner;
class Fraction{
    int n1;
    int n2;

    public Fraction() {
    }

    public Fraction(int n1, int n2) {
        this.n1 = n1;
        this.n2 = n2;
    }

    
    void setN1(int n1){
        this.n1 = n1;
    }

    int getN1(){
        return this.n1;
    }

    void setN2(int n2){
        this.n2 = n2;
    }

    int getN2(){
        return this.n2;
    }

    static boolean compare(Fraction f1 , Fraction f2){
        if(f1.n1 == f2.n1 && f1.n2 == f2.n2){
            return true;
        }
        else{
            return false;
        }
    }

    void display(){
        System.out.println("Integer 1 : " + this.n1);
        System.out.println("Integer 2 : " + this.n2);
    }

}

public class GradedTask3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Fraction f1 = new Fraction();

        System.out.println("Enter num 1 for fraction 1 : ");
        int num1 = sc.nextInt();
        f1.setN1(num1);

        System.out.println("Enter num 2 for fraction 1 : ");
        int num2 = sc.nextInt();
        f1.setN2(num2);

        f1.display();

        System.out.println("Enter num 1 for fraction 2 : ");
        num1 = sc.nextInt();

        System.out.println("Enter num 2 for fraction 2 : ");
        num2 = sc.nextInt();

        Fraction f2 = new Fraction(num1, num2);

        System.out.println("Fraction 2 :\n Num 1 : " + f2.getN1() + " Num 2 : " + f2.getN2());

        if(Fraction.compare(f1, f2) == true){
            System.out.println("Both fractions are equal : ");
        }
        else{
            System.out.println("Both fractions are not equal ");
        }
    }    
}
