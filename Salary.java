import java.util.Scanner;
public class Salary {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
            System.out.println("Enter Monthly Salary:");
            double salary=sc.nextDouble();
            System.out.println("Enter Total Working Days:");
            double workingdays=sc.nextDouble();
            System.out.println("Enter no of Days Attended:");
            double daysattended=sc.nextDouble();
            if(workingdays<=0||daysattended<=0||daysattended>workingdays){
                System.out.println("Invalid Attendence");
            }
            else{
                double Dailysalary=salary/workingdays;
                double PayableSalary=Dailysalary*daysattended;
                System.out.println("Daily Salary:"+Dailysalary);
                System.out.println("Payable Salary:"+PayableSalary);
            }
    }
}
