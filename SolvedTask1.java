import java.util.Scanner;
class ObjectPass{
    int value;

    void increment(ObjectPass a){
        a.value++;
    }
}

public class SolvedTask1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ObjectPass p1 = new ObjectPass();
        System.out.println("Enter the value of the object : ");
        p1.value = sc.nextInt();

        System.out.println("Before calling increment method the value of object is : " + p1.value);

        p1.increment(p1);

        System.out.println("After calling the increment method the value of object is : " + p1.value);
    }    
}
