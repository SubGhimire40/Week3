public class OperatorDemonstrations {

    public static void main(String[] args) {

        System.out.println("/nARITHMETIC OPERATORS");
        int a = 15;
        int b = 4;
        System.out.println("Initial values: a = " + a + ", b = " + b);
        System.out.println("a + b (Addition): " + (a + b));        
        System.out.println("a - b (Subtraction): " + (a - b));     
        System.out.println("a * b (Multiplication): " + (a * b));  
        System.out.println("a / b (Division): " + (a / b));       
        System.out.println("a % b (Modulus/Remainder): " + (a % b)); 


        System.out.println("\nUNARY OPERATORS (Increment/Decrement)");
        int x = 5;
        int y = 5;

        int resultPost = x++;
        System.out.println("Post-Increment (result = x++): " + resultPost); 
        System.out.println("x now: " + x);

        int resultPre = ++y;
        System.out.println("Pre-Increment (result = ++y): " + resultPre);  
        System.out.println("y now: " + y); 


        System.out.println("\nASSIGNMENT OPERATORS");
        int value = 20;
        System.out.println("Initial value: " + value);

        
        value += 10;
        System.out.println("After value += 10: " + value); 

        value -= 10; 
        System.out.println("After value -= 10: " + value); 


        System.out.println("\nRELATIONAL OPERATORS");
        int p = 10;
        int q = 7;
        System.out.println("p = 10, q = 7");
        System.out.println("p == q (Equal to): " + (p == q));       
        System.out.println("p != q (Not equal to): " + (p != q)); 
        System.out.println("p > q (Greater than): " + (p > q));     
        System.out.println("p <= q (Less than or equal to): " + (p <= q)); 


        System.out.println("\nLOGICAL OPERATOR");
        boolean condition1 = true;
        boolean condition2 = false;
        System.out.println("condition 1 = " + condition1 + ", condition2 = " + condition2);

        System.out.println("condition1 AND condition2: " + (condition1 && condition2)); 

        System.out.println("condition1 OR condition2: " + (condition1 || condition2)); 

        System.out.println("!condition1: " + (!condition1)); 


        System.out.println("\n TERNARY (CONDITIONAL) OPERATOR ");
        int age = 25;
        String activity = (age > 18 ? "Go Drive Around" : "Not old enough to drive");

        System.out.println("Age: " + age + "Years");
        System.out.println("Activity suggestion: " + activity); 
    }
}