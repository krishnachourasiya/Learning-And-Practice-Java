public class VariableAndDatatype {
    public static void main(String []args){
/*
    *   Variables can store different values of the same data type.
    *   A variable's value can change during program execution.
    *   Variable names should be meaningful and readable.
    *   Java is a strongly typed programming language.
    *   Local variables must be initialized before use.
    *   Variable names cannot contain spaces.
    *   Variable names cannot start with a digit.
*/
/*
    Data types specify the type of data a variable can store.

    Java data types are divided into two categories:
    1. Primitive Data Types
    2. Non-Primitive Data Types

    Primitive data types store simple values.

    Java has 8 primitive data types.

    *   byte stores small integer values.
    *   short stores short integer values.
    *   int stores integer values.
    *   long stores large integer values.

    *   float stores decimal values with single precision.
    *   double stores decimal values with double precision.

    *   char stores a single character.
    *   boolean stores true or false values.

    Non-primitive data types include String, Arrays, Classes, and Interfaces.
            >   String is used to store a sequence of characters.
            >   An array is used to store multiple values of the same data type under a single variable name, making data organization, access, and processing much faster and cleaner.
    *   Primitive data types have predefined sizes.
    *   Data types help in memory management and type safety.
*/
        byte b = 127;
        System.out.println("byte data type result = "+ b);
        
        short s = 130;
        System.out.println("short data type result = "+ s);

        int age = 20;
        System.out.println("age = "+ age);

        long l = 12345678999l;
        System.out.println("long data type result = " + l);
        
        float f = 20.87f;
        System.out.println("float data type result = " + f);
        
        double d = 3.14;
        System.out.println("double data type result = " + d);
        
        boolean bool = true;
        System.out.println("boolean data type result = " + bool);

        char ch = 'c';
        System.out.println("character data type result = " + ch);

        String name = "Krishna Chourasiya";
        System.out.println("name = " + name);

        int arr[] = {10,20,30,40,50};
        for(int i=0; i<arr.length; i++){
            System.out.println("arr index no. " + i + " value = "+ arr[i]);
        }
        
    }    
}
