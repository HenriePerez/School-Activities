
package perez_henrie;
import java.util.*;
public class VirtualMobileService_Perez_Henrie_James {
    public static void main(String[] args) {
        Scanner Obj = new Scanner (System.in);
        System.out.println("======================================");
        System.out.println ("     Virtual Mobile Service Menu "); 
        System.out.println("======================================");
        
        double balance = 1000;
        double dataBalance = .5;
         
        
       while (true){
            System.out.println("");
            System.out.println("[1] Check Balance. ");
            System.out.println("[2] Check Data Balance. ");
            System.out.println("[3] Buy Load. ");
            System.out.println("[4] Buy Promos. ");
            System.out.println("[5] Exit. ");
            
            System.out.println("Choose from the options");
            int pick = Obj.nextInt();
            
            switch (pick){
                case 1:
                    System.out.println("Your Balance is: PHP "+ balance);
                    System.out.println("");
                    System.out.println("");
                    
                    System.out.println("[1] Back To Menu");
                    System.out.println("");
                    System.out.println("[2] Exit");
                    System.out.println("");
                    
                    System.out.println("Enter Your Choice: ");
                    int balance2 = Obj.nextInt();
                    if (balance2 == 1){
                        System.out.println("Welcome Backus ");
                        break;
                    }else if (balance2 == 2){
                        System.out.println("Exiting. . . . . .");
                        System.out.println("Thank you for using DITO's Virtual Mobile Service Menu");
                        return;
                    }
                    break;
                    
                case 2:
                    System.out.println("Your data balance is: " + dataBalance + "GB");
                    System.out.println("");
                    System.out.println("");
                    
                    System.out.println("[1] Back To Menu");
                    System.out.println("");
                    System.out.println("[2] Exit");
                    System.out.println("");
                    System.out.println("Enter Your Choice: ");
                    
                    int d2balance = Obj.nextInt();
                    if (d2balance == 1){
                        System.out.println("Welcome Backus ");
                        break;
                    }else if (d2balance == 2){
                        System.out.println("Exiting. . . . . .");
                        System.out.println("Thank you for using DITO's Virtual Mobile Service Menu");
                        return;
                    }
                    break;
                    
                case 3:
                    System.out.println("Enter Load Amount ( PHP 10, PHP 30, PHP 50): ");
                    double load = Obj.nextDouble();
                    if (load == 10 || load == 30 || load == 50){
                        balance += load;
                        System.out.println("Load purchased successfully. New Balance: PHP "+ balance);         
                    }else{
                        System.out.println("Invalid amount. Please try again");
                    }
                    System.out.println("[1] Back To Menu");
                    System.out.println("");
                    System.out.println("[2] Exit");
                    System.out.println("");
                    
                    System.out.println("Enter Your Choice: ");
                    int buyload = Obj.nextInt();
                    if (buyload == 1){
                        System.out.println("Welcome Backus ");
                        break;
                    }else if (buyload == 2){
                        System.out.println("Exiting. . . . . .");
                        System.out.println("Thank you for using DITO's Virtual Mobile Service Menu");
                        return;
                    }
                    break;
                case 4:
                    System.out.println("All Current Available Promos");
                    System.out.println("[1] DITO 30 - 3 days All Access 2GB Data");
                    System.out.println("[2] DITO 50 - 7 days All Access 5GB Data");
                    System.out.println("[3] DITO 99 - 15 days All Access 9GB Data");
                    
                    System.out.println("Enter Promo Number: ");
                    int promo = Obj.nextInt();
                    
                    if (promo == 4){
                        break;
                        
                    }
                    double promoprice = 0;
                    double newbalance = 0;
                    switch (promo){
                        case 1:
                            promoprice = 20;
                            newbalance = 2;
                            break;
                        case 2:
                            promoprice = 50;
                            newbalance = 5;
                            break;
                        case 3:
                            promoprice = 99;
                            newbalance = 10;
                            break;
                        default:
                            System.out.println("Invalid Promo");
                            continue;

                    }
                    if (balance >= promoprice || dataBalance == newbalance){
                        balance -= promoprice;
                        dataBalance += newbalance;
                        System.out.println("You have succesfully purchased a promo! Remaining Balance: PHP "+ balance);
                        System.out.println("Your New data balance is: " + dataBalance + "GB");
                        System.out.println("");
                        System.out.println("");
                    } else{
                        System.out.println("Insufficient balance: Buy more load.");
                    }
                    
                    System.out.println("[1] Back To Menu");
                    System.out.println("");
                    System.out.println("[2] Exit");
                    System.out.println("");
                    
                    System.out.println("Enter Your Choice: ");
                    int prmo = Obj.nextInt();
                    if (prmo == 1){
                        System.out.println("Welcome Backus ");
                        break;
                    }else if (prmo == 2){
                        System.out.println("Exiting. . . . . .");
                        System.out.println("Thank you for using DITO's Virtual Mobile Service Menu");
                        return;
                    }
                    break;
                case 5:
                    System.out.println("Exiting. . . . . .");
                    System.out.println("Thank you for using DITO's Virtual Mobile Service Menu");
                    System.out.println("");
                    System.out.println("Do you want to open the menu again?");
                    System.out.println("[1] Yes");
                    System.out.println("[2] No");
                    int pick2 = Obj.nextInt();
                    
                    switch (pick2){
                        case 1:
                            System.out.println("");
                            System.out.println("Welcome Backus :");
                            break;
                            
                        case 2:
                            System.out.println("");
                            System.out.println("Exiting. . . . . .");
                            System.out.println("Thank you for using DITO's Virtual Mobile Service Menu");
                            break;
                            
                            
                    }
                    if (pick2 == 1){
                        break;
                    }else if (pick2 == 2){
                        return;
                    }
                    break;
                    
                    
                default:
                    System.out.println("Invalid Options: Please pick a valid option provided.");
                    
                
                    
                    
                    
                    
                    
            }
            
       }
        
            
        
            
        
                    
        
        
        
    }
    
}
