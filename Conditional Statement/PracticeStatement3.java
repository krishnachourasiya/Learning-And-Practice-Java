public class PracticeStatement3 {
    public static void main(String[] args) {
/*
    //  Problem Statement => Implement a program to calculate the product of three positive integer values. However, if one of the integers is 7, consider only the values to the right of 7 for calculation. If 7 is the last integer, then display -1.

    Note: Only one of the three values can be 7.
    
    Sample Input   =>   Ouput
    1,5,3               15
    3,7,8               8
    7,2,9               18
    2,6,7               -1
*/

        int num1 = 1;
        int num2 = 5;
        int num3 = 7;

        if(num3 == 7){
            System.out.println(-1);
        }
        else if(num2 == 7){
            System.out.println(num3);
        }
        else if(num1 == 7){
            System.out.println(num2 * num3);
        }
        else{
            System.out.println(num1 * num2 * num3);
        }
    }    
}
