import java.util.Scanner;

public class BankAccount {

    // making sure the balance is pricate
    private  Double accountbalance;
    
    // set and get functions for balance
    public  BankAccount(double accountbalance){
        this.accountbalance=accountbalance;
    }
    
     public void setaccountbalance(double accountbalance){
        this.accountbalance=accountbalance;
     }
     
     //Return the ballance
     public double getaccountbalnce(){
        return accountbalance;
     }

     //deposit function
     public void deposit(double amount){
        accountbalance+=amount;
     }
     // withdraw function
     public void withdraw(double amount){
        if(accountbalance>=amount){
            accountbalance-=amount;
        }
        else{
            System.out.println("insufficient funds!!");
        }
     }


    public static void main(String[] args) {
        //setting the balance
        BankAccount emp = new BankAccount(900.0);
        Scanner scanner=new Scanner(System.in);
    
        // Allows the user to choose the options
        System.out.println("Hello, "+
        "\n if you want to check your balance press 0"+
        "\n If you want to deposit press 1"+
        "\n If you want to withdraw press 2"+
        "\n If you want to cancel this transaction press 99");
        int i=0;
        i=scanner.nextInt();

       while (i!=99) {
        
       
        switch (i) {
            // Options for depositing the money
            case 1:
            double depositamount=0;
            int idep=0;
            System.out.println("If you want to deposit:"+
            "\n press 1 for 100"+
            "\n press 2 for 200"+
            "\n press 3 for another amount");
            idep=scanner.nextInt();
            switch (idep) {
                case 1:
                depositamount=100.0;
                emp.deposit(depositamount);
                System.out.println("Your new balance is R"+emp.getaccountbalnce());
                    
                    break;
                case 2:
                depositamount=200.0;
                emp.deposit(depositamount);
                System.out.println("Your new balance is R"+emp.getaccountbalnce());

                 break;
                case 3:
                System.out.print("how much you want to deposit : R");
            
                depositamount=scanner.nextDouble();
                emp.deposit(depositamount);
                System.out.println("Your new balance is R"+emp.getaccountbalnce());

                 break;
                default:
                 System.out.println("invalid option!!!!");
                    break;
            }
                break;
            // withdrawing the money
            case 2:
            double withdrawamount=0;
            int iwith=0;
             System.out.println("If you want to withdraw:"+
            "\n press 1 for 100"+
            "\n press 2 for 200"+
            "\n press 3 for another amount");
            iwith=scanner.nextInt();
            switch (iwith) {
                case 1:
                    withdrawamount=100;
                    emp.withdraw(withdrawamount);
                    System.out.println("Your new balance is R"+emp.getaccountbalnce());
                    break;
            
                case 2:
                withdrawamount=200;
                emp.withdraw(withdrawamount);
                System.out.println("Your new balance is R"+emp.getaccountbalnce());
                
                  break;
                case 3: 
                System.out.print("how much you want to withdraw: R");
                withdrawamount=scanner.nextDouble();
                emp.withdraw(withdrawamount);
                System.out.println("Your balance is R"+emp.getaccountbalnce());
                  break;
                default:
                System.out.println("invalid option!!!!");
                    break;
            }


                break;
                // for checking the balance
            case 0:
            System.out.println("Your balance: R"+emp.getaccountbalnce());
             break;
            default:
                break;
        }

        // for doing another transaction
        System.out.println(
        "\n if you want to check your balance press 0"+
        "\n If you want to deposit press 1"+
        "\n If you want to withdraw press 2"+
        "\n If you want to cancel this transaction press 99");

        i=scanner.nextInt();
    }


       scanner.close();
        System.out.println("\n Thank you for using this bank.");
    
    }
}