
package bariquit.prelim;

import java.util.Scanner;

public class BariquitPrelim {

   
    public static void main(String[] args) {
    Scanner sc = new Scanner (System .in);
   
        System.out.print("Enter hourly wage:");
        float wage = sc.nextInt();
        
        System.out.print("Enter hours worked:");
        float hours= sc.nextInt();
                 
       float pay = wage * hours;
       
        System.out.printf("Total daily pay: %.2f\n", pay);
        
   
    }
    
}
