import java.util.Scanner;

public class mp8extended {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Product Code: ");
        String pc = sc.nextLine();

        if(pc.equals("A") || pc.equals("a")){
            Scanner acsr = new Scanner(System.in);
            System.out.print("Enter product name: ");
            String prdct = acsr.nextLine();
            double price = 800;
            System.out.println("Price: "+price);
            System.out.print("Enter product quantity: ");
            double quan = acsr.nextDouble();
            System.out.println("Product is discounted 10%");
            double totalpnd = price*quan;
            double discount = totalpnd*.1;
            double totalpwd = totalpnd-discount;
            System.out.print("The total price is "+totalpwd);
        }
        else if(pc.equals("B") || pc.equals("b")){
            Scanner acsr = new Scanner(System.in);
            System.out.print("Enter product name: ");
            String prdct = acsr.nextLine();
            double price = 1500;
            System.out.println("Price: "+price);
            System.out.print("Enter product quantity: ");
            double quan = acsr.nextDouble();
            System.out.println("Product is discounted 5%");
            double totalpnd = price*quan;
            double discount = totalpnd*.05;
            double totalpwd = totalpnd-discount;
            System.out.print("The total price is "+totalpwd);
        }
        else if(pc.equals("U") || pc.equals("u")){
            Scanner acsr = new Scanner(System.in);
            System.out.print("Enter product name: ");
            String prdct = acsr.nextLine();
            double price = 1000;
            System.out.println("Price: "+price);
            System.out.print("Enter product quantity: ");
            double quan = acsr.nextDouble();
            System.out.println("Product is discounted 12%");
            double totalpnd = price*quan;
            double discount = totalpnd*.12;
            double totalpwd = totalpnd-discount;
            System.out.print("The total price is "+totalpwd);
        }
        else if(pc.equals("D") || pc.equals("d")){
            Scanner acsr = new Scanner(System.in);
            System.out.print("Enter product name: ");
            String prdct = acsr.nextLine();
            double price = 1800;
            System.out.println("Price: "+price);
            System.out.print("Enter product quantity: ");
            double quan = acsr.nextDouble();
            System.out.println("Product is discounted 15%");
            double totalpnd = price*quan;
            double discount = totalpnd*.15;
            double totalpwd = totalpnd-discount;
            System.out.print("The total price is "+totalpwd);
        }
        else{
            System.out.println("Invalid");
        }
    }
}