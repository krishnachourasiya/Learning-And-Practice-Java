import java.util.*;
public class Question3 {
    public static void main(String []args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number1 = ");
        int num1 = sc.nextInt();
        System.out.print("Enter number2 = ");
        int num2 = sc.nextInt();
        System.out.print("Enter number3 = ");
        int num3 = sc.nextInt();

        if(num1 > num2 && num1 > num3){
            System.out.println("num1 = "+ num1 + " is big");
        }
        else if(num2 > num1 && num2 > num3){
            System.out.println("num2 = "+ num2 + " is big");
        }
        else{
            System.out.println("num3 = "+ num3 + " is big");
        }
        sc.close();
    }
}
