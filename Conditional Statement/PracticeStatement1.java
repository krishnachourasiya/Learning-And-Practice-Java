public class PracticeStatement1 {
    public static void main(String[] args) {

        //  Problem Statement => Implement a program to display the sum of two given numbers if the numbers are same. If the numbers are not same, display the double of the sum.
        int num1 = 5;
        int num2 = 6;
        int sum ;
        if(num1 == num2){
            sum = num1 + num2;
            System.out.println(sum);
        }
        else{
            sum = num1 + num2;
            int result = sum * 2;
            System.out.println(result);
        }
    }    
}
