public class VariableAndDatatype {
    public static void main(String []args){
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
