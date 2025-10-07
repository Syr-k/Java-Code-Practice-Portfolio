import java.util.Scanner;

public class mp9extended {
    public static void main(String[] args){
        System.out.println("Earnings: ");
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Employee Name: ");
        String ename = sc.nextLine();
        System.out.print("Enter Employee Position Code: ");
        String ec = sc.nextLine();

        if(ec.equals("M")){
            int Manager = 50000;
            System.out.println("Manager"+"\n"+"Basic pay: "+Manager);
            System.out.println("Deductions:");
            double tax = Manager * 0.10;
            System.out.println("Tax:"+tax);
            double sss = Manager * 0.05;
            System.out.println("SSS: "+sss);
            Scanner mn = new Scanner(System.in);
            System.out.print("Enter number of days absent: ");
            double absences = mn.nextDouble();
            double tardiness = absences*2500;
            double stupidshit = tax + sss + tardiness;
            System.out.println("Deductions: "+stupidshit+"\n");
            double net = Manager - stupidshit;
            System.out.println(ename+"\n"+"Employee position: Manager"+"\n"+"Days absent: "+absences+"\n"+"Net Pay: "+net);
        }
        if(ec.equals("S")){
            int Staff = 20000;
            System.out.println("Staff"+"\n"+"Basic pay: "+Staff);
            System.out.println("Deductions:");
            double tax = Staff * 0.10;
            System.out.println("Tax:"+tax);
            double sss = Staff * 0.05;
            System.out.println("SSS: "+sss);
            Scanner mn = new Scanner(System.in);
            System.out.print("Enter number of days absent: ");
            double absences = mn.nextDouble();
            double tardiness = absences*1000;
            double stupidshit = tax + sss + tardiness;
            System.out.println("Deductions: "+stupidshit+"\n");
            double net = Staff - stupidshit;
            System.out.println(ename+"\n"+"Employee position: Staff"+"\n"+"Days absent: "+absences+"\n"+"Net Pay: "+net);
        }
        if(ec.equals("V")){
            int SV = 30000;
            System.out.println("Supervisor"+"\n"+"Basic pay: "+SV);
            System.out.println("Deductions:");
            double tax = SV * 0.10;
            System.out.println("Tax:"+tax);
            double sss = SV * 0.05;
            System.out.println("SSS: "+sss);
            Scanner mn = new Scanner(System.in);
            System.out.print("Enter number of days absent: ");
            double absences = mn.nextDouble();
            double tardiness = absences*1500;
            double stupidshit = tax + sss + tardiness;
            System.out.println("Deductions: "+stupidshit+"\n");
            double net = SV - stupidshit;
            System.out.println(ename+"\n"+"Employee position: Supervisor"+"\n"+"Days absent: "+absences+"\n"+"Net Pay: "+net);
        }
        if(ec.equals("T")){
            int MAIN = 10000;
            System.out.println("Maintenance"+"\n"+"Basic pay: "+MAIN);
            System.out.println("Deductions:");
            double tax = MAIN * 0.10;
            System.out.println("Tax:"+tax);
            double sss = MAIN * 0.05;
            System.out.println("SSS: "+sss);
            Scanner mn = new Scanner(System.in);
            System.out.print("Enter number of days absent: ");
            double absences = mn.nextDouble();
            double tardiness = absences*500;
            double stupidshit = tax + sss + tardiness;
            System.out.println("Deductions: "+stupidshit+"\n");
            double net = MAIN - stupidshit;
            System.out.println(ename+"\n"+"Employee position: Maintenance"+"\n"+"Days absent: "+absences+"\n"+"Net Pay: "+net);
        }
    }
}
