import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

class Transaction{
    private String type;
    private double amount;
    private Date date;

    public Transaction(String type, double amount) {
        this.type = type;
        this.amount = amount;
        this.date = new Date();
    }

    public String toString(){
        return "[" + date + "] "+ type + ": Rs" + amount;
    }
}

class Account{
    private String accountNo ;
    private double balance ;
    private List<Transaction> transactions ;

    public Account(String accountNo , double balance){
        this.accountNo = accountNo;
        this.balance = balance;
        transactions = new ArrayList<>();
        this.transactions.add(new Transaction("Initial Deposit", balance));
    }

    public void deposit(double amount){
        balance += amount;
        transactions.add(new Transaction("Deposit", amount));
        System.out.println("Amount Deposited successfully.");
    }

    public void withdraw(double amount){
        if(balance < amount){
            System.out.println("Insufficient Funds.");
            return ;
        }
        balance -= amount;
        transactions.add(new Transaction("Withdraw", amount));
        System.out.println("Amount Withdrawn successfully.");
    }

    public void showBalance(){
        System.out.println("Account No: " + accountNo + " Available Balance: Rs " + balance);
    }

    public void transferFunds(Account reciever , double amount){
        if(this.balance < amount){
            System.out.println("Insufficient Funds.");
            return ;
        }
        if(amount <= 0){
            System.out.println("Transferable amount must be greater than 0.");
            return ;
        }
        balance -= amount;
        this.transactions.add(new Transaction("Transferred to Ac:" + reciever.getAccNo(), amount));
        reciever.balance += amount;
        reciever.transactions.add(new Transaction("Recieved From :" + this.getAccNo(), amount));
        System.out.println("Amount transferred successfully.");
    }

    public void showTransactions(){
        System.out.println("-----Transaction History------");
        for(Transaction t:transactions){
            System.out.println(t.toString());
        }
    }

    public String getAccNo(){
        return accountNo;
    }
}

public class Ass2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Map <String , Account> accMap = new HashMap<>();

        while (true) {
            System.out.println("\n--------------Bank Menu--------------");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Transfer Funds");
            System.out.println("5. Show Balance");
            System.out.println("6. Show Transactions");
            System.out.println("7. Exit");
            System.out.println();
            System.out.print("Enter choice: ");
            int ch = sc.nextInt();


            switch (ch) {
                case 1:{
                    System.out.print("Enter account number: ");
                    String accNo = sc.next();
                    if(accMap.containsKey(accNo)) System.out.println("Account already exists.");
                    else{
                        System.out.print("Enter initial deposit: ");
                        double amount = sc.nextDouble();
                        accMap.put(accNo, new Account(accNo, amount));
                        System.out.println("Account created :" + accNo);
                    }
                    break ;
                }
            
                case 2:{
                    System.out.print("Enter account number: ");
                    String accNo = sc.next();
                    Account account = accMap.get(accNo);
                    if (account != null) {
                        System.out.print("Enter amount: ");
                        double amt = sc.nextDouble();
                        account.deposit(amt);
                    } 
                    else System.out.println("Account not found.");
                    break ;
                }

                case 3:{
                    System.out.print("Enter account number: ");
                    String accNo = sc.next();
                    Account account = accMap.get(accNo);
                    if (account != null) {
                        System.out.print("Enter amount: ");
                        double amt = sc.nextDouble();
                        account.withdraw(amt);
                    }
                    else System.out.println("Account not found.");
                    break ;
                }
                    
                case 4:{
                    System.out.print("From account: ");
                    String from = sc.next();
                    System.out.print("To account: ");
                    String to = sc.next();
                    System.out.print("Amount: ");
                    double amt = sc.nextDouble();

                    Account accFrom = accMap.get(from);
                    Account accTo = accMap.get(to);

                    if (accFrom != null && accTo != null) accFrom.transferFunds(accTo, amt); 
                    else System.out.println("Invalid account(s).");
                    break ;
                }

                case 5:{
                    System.out.print("Enter account number: ");
                    String accNo = sc.next();
                    Account account = accMap.get(accNo);
                    if(account != null) account.showBalance();
                    else System.out.println("Account not found.");
                    break ;
                }

                case 6:{
                    System.out.print("Enter account number: ");
                    String accNo = sc.next();
                    Account account = accMap.get(accNo);
                    if(account != null) account.showTransactions();
                    else System.out.println("Account not found.");
                    break ;
                }

                case 7:{
                    System.out.println("Thanks for using the PTC Bank App.");
                    return;
                }

                default:{
                    System.out.println("Invalid choice.");
                }  
            }
        }
    }
}
