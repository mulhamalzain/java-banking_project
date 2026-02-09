import java.util.Scanner;

public class track {
    public static void main(String[] args) {
            boolean keepgoing = true;
    Scanner scanner = new Scanner(System.in);
    System.out.println("Enter the acount's balance ");
    double balance = scanner.nextDouble();
    while (keepgoing){
        System.out.println("if you want to withdraw money type 1, if you want to deposit money type 2, if you want to check your balance type 3, if you want to transfer money type 4, if you want to invest type 5,if you want to save money in savings acount type 6,if you want to exit type 7");
        int states = scanner.nextInt();
        switch (states) {
        case 1:
                withdraw(balance , scanner);
                break;
         case 2:
                  diposite(balance , scanner);
                break;
        case 3:
                checking(balance , scanner);
                break;
        case 4:
                transfer(balance , scanner);
                break;
        case 5:
                invest(balance , scanner);
                break;
         case 6:
                savingss(balance , scanner);
                break;
         case 7:
               keepgoing = false ;
                break;    
         default:
                System.out.println("invalid choise") ;        
        }
        if(!keepgoing){
            break;
        }
       
        System.out.println("if you want another operation type yes if not type no");
        scanner.nextLine();
        String S2 = scanner.nextLine().toLowerCase().trim();
        if (!S2.equals("yes")){
            keepgoing = false ;
        }
     
    }
    }
    public static double   withdraw(double balance , Scanner scanner){
             System.out.println("enter withdrawal amount");
            double amo = scanner.nextDouble();
            double WD = balance - amo ;
            while (WD <0){
                System.out.println("you dont have enough money to withdraw that amout , enter again");
                  amo = scanner.nextDouble();
                  WD = balance - amo ;
            }
            System.out.println("the money left in your aacount: "+ WD);
            return WD ;
    }
      
    public static double   diposite(double balance , Scanner scanner){
         System.out.println("enter diposite amount");
                double amo1 = scanner.nextDouble();
                double DP = balance + amo1 ;
               System.out.println("the money in your aacount: "+ DP);
               return DP ;
    }

    public static void  checking(double balance , Scanner scanner) {
        System.out.println("your account balance: "+ balance);
    }
        public static double  transfer(double balance , Scanner scanner){
             System.out.println("enter transfer amount");
            double amo2 = scanner.nextDouble();
                double TR = balance - amo2 ;
                     while (TR <0){
                System.out.println("you dont have enough money to withdraw that amout , enter again");
                  amo2 = scanner.nextDouble();
                  TR = balance - amo2 ;
            }
                System.out.println("the money left in your aacount"+ TR);
                return TR;
    }
           public static double invest(double balance , Scanner scanner){
                double investAcount = 0.0 ;
             System.out.println("enter investing amount");
            investAcount= scanner.nextDouble();
            double BA = balance - investAcount ;
                          while (BA <0){
                System.out.println("you dont have enough money to invest that amout , enter again");
              investAcount= scanner.nextDouble();
            }
        System.out.println("the money in your investing aacount: "+ investAcount);
        return BA ;
    }
            public static double  savingss(double balance , Scanner scanner){
                double savingsAcount = 0.0 ;
             System.out.println("enter investing amount");
            savingsAcount= scanner.nextDouble();
            double SLO = balance - savingsAcount ;
                  while (SLO <0){
                System.out.println("you dont have enough money to invest that amout , enter again");
              savingsAcount= scanner.nextDouble();
            }
        System.out.println("the money in your investing aacount: "+ savingsAcount);
        return SLO;
    }


}
