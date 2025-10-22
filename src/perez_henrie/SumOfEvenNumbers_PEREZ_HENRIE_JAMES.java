
package perez_henrie;
import java.util.*;
public class SumOfEvenNumbers_PEREZ_HENRIE_JAMES {
    public static void main(String[] args) {
        Scanner Obj = new Scanner (System.in);
        System.out.println("====================");
        System.out.println("SUM OF EVEN NUMBERS");
        System.out.println("====================");
        System.out.println("Enter a number: ");
        int num = Obj.nextInt();
        int sum = 0;
        for (int i = 1 ; i <= num ; i++){
           if (i % 2 == 0){
               sum += i;
           }
        }
        System.out.println("The Sum of Even Number from 1 to " + num + " is " + sum);
            
            
        
        
        
    }
}
