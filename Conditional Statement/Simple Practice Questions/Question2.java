import java.util.*;

public class Question2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter age = ");
        int age = sc.nextInt();

        if(age >= 18){
            System.out.println("Valid for vote");
        }
        else{
            System.out.println("Not Valid for vote");
        }
        sc.close();
    }    
}
