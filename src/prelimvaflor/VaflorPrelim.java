
package prelimvaflor;

import java.util.Scanner;

public class VaflorPrelim {
    public static void main(String[]args){
        Scanner input = new Scanner (System.in);
        
        System.out.println("Enter Price of The Item:");
        float item = input.nextFloat();
        
        System.out.println("Enter Quantity:");
        int quan = input.nextInt();
        
        System.out.println("Total Amount:"+(quan * item));
    }
}
