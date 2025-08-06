package Practical_Day3;
import java.util.Scanner;
public class loopCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean running= true;
        while(running){
            System.out.println("Enter the number one: ");
            int num1 =sc.nextInt();
            System.out.println("Enter the number two: ");
            int num2=sc.nextInt();
            System.out.println("Enter the operator: ");
            char op=sc.next().charAt(0);
            if(op=='+'){
                System.out.println(num1+num2);
            }
            else if(op=='-'){
               System.out.println(num1-num2);
            }
            else if(op=='%'){
                System.out.println(num1%num2);
            }   
            else if(op=='/'){
                System.out.println(num1/num2);
            }
            else if(op=='*'){
                System.out.println(num1*num2);      
            }
            else{
                System.out.println("Error 404! Enter valid operation: ");
            }
            System.out.println("Do you want to rerun? Enter 0, if No and 1, if yes.");
            int rerun = sc.nextInt();
            if (rerun==0){
                running= false;
            }
        }
        sc.close();
    }
}
