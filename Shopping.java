import java.util.Scanner;
public class Shopping{
  

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        double subtotal=0;
        for(int i=1;i<=5;i++){
            System.out.println("Enter Price:"+i);
            double price=sc.nextDouble();
            System.out.println("Enter Quantity");
            double quantity=sc.nextDouble();
              subtotal=price*quantity;

        }
     
        double gst=subtotal*18/100;
        double discount=0;
        if(subtotal>3000){
                 discount=subtotal*5/100;
        }
        double finalbill=subtotal+gst-discount;
        System.out.println("Subtotal:"+subtotal);
        System.out.println("Gst:"+gst);
        System.out.println("Discount:"+discount);
        System.out.println("FinalBill:"+finalbill);

    }
}