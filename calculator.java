package calculator;

import java.util.*;

public class calculator {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the first number ");
        int a = sc.nextInt();

        System.out.print("Enter the Second number ");
        int b = sc.nextInt();

        System.out.print("Enter the Operation ");
        char c = sc.next().charAt(0);


        float d;

        switch (c) {
            case '+':
                d = a + b;
                System.out.print(a + "+" + b+ "=" +d);
                break;
            
            case '-':
                d = a - b; 
                System.out.print(a + "-" + b+ "=" +d);
                break;

            case '*':
                d = a * b;
                System.out.print(a + "*" + b+ "=" +d);
                break;

            case '/':
                if (b == 0) {
                    System.out.print("Cannot divide by zero");
                } else {
                    d = (float) a / b;
                    System.out.print(a + "/" + b + "=" + d);
                }
                break;
        
            default:
                System.out.print("Invalid Operation");
                break;
        }

        sc.close();
    }
}