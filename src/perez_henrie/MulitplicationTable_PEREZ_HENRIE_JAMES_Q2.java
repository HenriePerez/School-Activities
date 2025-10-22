
package perez_henrie;
import java.util.*;
public class MulitplicationTable_PEREZ_HENRIE_JAMES_Q2 {
    public static void main(String[] args) {
        Scanner Obj = new Scanner (System.in);
        System.out.println("MULTIPLICATION TABLE");
        System.out.println("Enter a number: ");
        
        int num = Obj.nextInt();
        System.out.println("==================");
        for (int i = 0 ; i <= 10 ; i++){
          int product = num * i;
            System.out.println(num + " * " + i +" = "+ product);
        
        }
        
    }
    
}
