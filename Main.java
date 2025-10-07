import java.util.Scanner;

public class Main{
    public static void main(String[] args){
        System.out.println("Input your first number");
        Scanner sc = new Scanner(System.in);
        float num1 = sc.nextFloat();
        System.out.println("Input your second number");
        float num2 = sc.nextFloat();
        float sum= num1 + num2;
        System.out.println("The sum of "+num1+" and "+num2+" is "+sum);
    }
}