import java.util.Scanner;
class Complex{
    private double  real;
    private double  imag;

    public Complex() {
        this.real = 0.0;
        this.imag = 0.0;
    }

    public Complex(double real, double imag) {
        this.real = real;
        this.imag = imag;
    }

    
    Object add(Complex b) {
        Complex c2 = new Complex((this.real + b.real), (this.imag + b.imag));

        return c2;
    }

    void show(){
        System.out.println("Real : " + this.real);
        System.out.println("Imag : " + this.imag);
    }
}



public class SolvedTask2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter real Number for object 1 : ");
        double r = sc.nextDouble();

        System.out.println("Enter imaginary Number for object 1 : ");
        double i = sc.nextDouble();

        Complex c1 = new Complex(r, i);

        Complex c2 = new Complex(5,5);

        Complex c3 = (Complex)(c1.add(c2));

        c3.show();
    }
}
