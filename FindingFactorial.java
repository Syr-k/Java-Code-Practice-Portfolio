import java.util.Scanner;



public class FindingFactorial{
        public static void main(String[] args) {
            System.out.println("What number do you want to find a factorial for?");
            Scanner number = new Scanner(System.in);
            int input = number.nextInt();
            int result = 1;
            for(int i=input; i > 0; i--){
                result += i;
            }
            System.out.println("The Factorial of "+input+" is "+result);
    }
};
