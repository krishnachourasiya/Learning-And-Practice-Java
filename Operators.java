public class Operators {
    public static void main(String[] args) {
        //  Arithmetic Operator => Arithmetic operators are used to perform mathematical operations.
        int num1 = 50;
        int num2 = 5;
        System.out.println("num1 = "+ num1 + " and num2 = "+num2 + "\n");

        System.out.println("========== Arithmetic Operators ==========");
        System.out.println("additon = " + (num1 + num2));
        System.out.println("substraction = " + (num1 - num2));
        System.out.println("multiplication = " + (num1 * num2));
        System.out.println("division = " + (num1 / num2));
        System.out.println("modulo = " + (num1 % num2));

        System.out.println();
        //  Relational Operator
        System.out.println("========== Relational Operators ==========");
        System.out.println("using (>) sign => "+ (num1 > num2));
        System.out.println("using (>=) sign => "+ (num1 >= num2));
        System.out.println("using (<) sign => "+ (num1 < num2));
        System.out.println("using (<=) sign => "+ (num1 <= num2));
        System.out.println("using (==) sign => "+ (num1 == num2));
        System.out.println("using (!=) sign > "+ (num1 != num2));

        System.out.println();
        //  Unary Operator => Unary operators work with a single operand.
        int a = 10;
        System.out.println("========== Unary Operators ==========");
        // Unary plus (+) indicates a positive value.
        System.out.println("Unary Plus = " + (+a));

        // Unary minus (-) changes the sign of a value.
        System.out.println("Unary Minus = " + (-a));

        // Increment (++) increases the value by 1.
        System.out.println("Pre Increment = " + (++a));

        // Decrement (--) decreases the value by 1.
        System.out.println("Pre Decrement = " + (--a));

        // Post-increment returns the current value, then increases it.
        System.out.println("Post Increment = " + (a++));

        // Post-decrement returns the current value, then decreases it.
        System.out.println("Post Decrement = " + (a--));
        System.out.println();

        //  Assignment Operator => Assignment operators assign or update variable values.
        System.out.println("========== Assignment Operators ==========");
        // Simple assignment (=) assigns a value.
        int x = 20;
        System.out.println("Assignment = " + x);

        // Addition assignment (+=) adds and assigns.
        x += 5;
        System.out.println("Addition Assignment = " + x);

        // Subtraction assignment (-=) subtracts and assigns.
        x -= 5;
        System.out.println("Subtraction Assignment = " + x);

        // Multiplication assignment (*=) multiplies and assigns.
        x *= 2;
        System.out.println("Multiplication Assignment = " + x);

        // Division assignment (/=) divides and assigns.
        x /= 2;
        System.out.println("Division Assignment = " + x);

        // Modulus assignment (%) stores the remainder.
        x %= 3;
        System.out.println("Modulus Assignment = " + x);

        System.out.println();

        //  Logical Operator => Logical operators combine or reverse boolean conditions.
        System.out.println("========== Logical Operators ==========");
        int age = 20;
        boolean hasID = true;

        // Logical AND (&&) returns true when both conditions are true.
        System.out.println("Logical AND = " + (age >= 18 && hasID));

        // Logical OR (||) returns true when at least one condition is true.
        System.out.println("Logical OR = " + (age >= 18 || hasID));

        // Logical NOT (!) reverses the boolean result.
        System.out.println("Logical NOT = " + (!hasID));

        System.out.println();

        //  Bitwise Operator => Bitwise operators perform operations on individual bits.
        System.out.println("========== Bitwise Operators ==========");
        int p = 5;  // Binary: 0101
        int q = 3;  // Binary: 0011

        // Bitwise AND (&) returns 1 when both bits are 1.
        System.out.println("Bitwise AND = " + (p & q));

        // Bitwise OR (|) returns 1 when either bit is 1.
        System.out.println("Bitwise OR = " + (p | q));

        // Bitwise XOR (^) returns 1 when bits are different.
        System.out.println("Bitwise XOR = " + (p ^ q));

        // Bitwise NOT (~) reverses all bits.
        System.out.println("Bitwise NOT = " + (~p));

        int number = 8;  // Binary: 1000

        // Left shift (<<) shifts bits to the left.
        System.out.println("Left Shift = " + (number << 1));

        // Signed right shift (>>) shifts bits to the right.
        System.out.println("Right Shift = " + (number >> 1));

        System.out.println();
        
        //  Ternary Operator => Ternary operator is a short form of if-else.
        //  Syntax: condition ? valueIfTrue : valueIfFalse
        System.out.println("========== Ternary Operators ==========");
        int marks = 75;
        String result = (marks >= 40) ? "Pass" : "Fail";
        System.out.println("Result = " + result);

        System.out.println();

        //  Instance Operator => instanceof checks whether an object belongs to a particular type.
        System.out.println("========== instanceof Operator ==========");
        String name = "Java";
        System.out.println("Is name a String? " + (name instanceof String));
    }    
}
