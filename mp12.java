import java.util.Scanner;

public class mp12{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your age: ");
        int Age = sc.nextInt();
        if(Age<= 1){
            System.out.print("Your age classification is Infant");
        }
        if(Age >= 2 && Age <=4){
            System.out.print("Your age classification is Toddler");
        }
        if(Age >= 5 && Age <= 12){
            System.out.print("Your age classification is Childhood");
        }
        if(Age >= 13 && Age <=19){
            System.out.print("Your age classification is Adolescence/Teen Years");
        }
        if(Age >= 20 && Age <= 39){
            System.out.print("Your age classification is Adulthood");
        }
        if(Age >=40 && Age <=59){
            System.out.print("Your age classification is Middle age");
        }
        if(Age >=60){
            System.out.print("Your age classification is Older Adulthood/Senior");
        }
        else{
            System.out.print("Invalid age");
        }
    }
}