import java.util.*;
class InvalidPinException extends Exception{
	public InvalidPinException(String message){
		super(message);
	}
}
class  InSufficientBalanceException extends Exception{
	public InSufficientBalanceException(String message){
		super(message);
	}
}

class ATM{
	private int balance;
	private final int pin=1234;
	private List<String> transactions;
	public ATM(int initialBalance){
		this.balance=initialBalance;
		this.transactions=new ArrayList<>();
		transactions.add("Account created with balance: " + initialBalance);
	}
	public void verifyPin(int enteredPin)throws InvalidPinException{
		if(enteredPin!=pin){
			throw new InvalidPinException("Invalid PIN! Please try again.");
		}
	}
	public int checkBalance(){
		transactions.add("Checked balance: "+balance);
		return balance;
	}
	public void deposit(int amount)throws IllegalArgumentException{
		if(amount<=0){
			throw new IllegalArgumentException("Deposit amount must be greater than zero!");
		}
		balance+=amount;
		transactions.add("Deposited: "+amount+" | Balance: "+balance);
		System.out.println("Succesfully deposited: "+amount);
	}
	public void withdraw(int amount) throws InSufficientBalanceException,IllegalArgumentException{
		if(amount<=0){
			throw new IllegalArgumentException("withdrawal amount must be greater than zero!");
		}
		if(amount>balance){
			throw new InSufficientBalanceException("Insufficient balance! Available: " + balance);
		}
		balance-=amount;
		transactions.add("Withdrew: " + amount + " | Balance: " + balance);
		System.out.println("Successfully withdrawn: " + amount);
	}
	public void showTransactionHistory(){
		System.out.println("\n===== Full Transaction History =====");
		if(transactions.isEmpty()){
			 System.out.println("No transactions yet.");
		}
		else{
			for(String record:transactions){
				 System.out.println(record);
			}
		}
	}
	public void showLastNTransactions(int n){
		System.out.println("\n===== Last " + n + " Transactions =====");
		if (transactions.isEmpty()) {
            System.out.println("No transactions yet.");
            return;
        }
		int size=transactions.size();
		int start=Math.max(0,size-n);
		for(int i=start;i<size;i++){
			System.out.println(transactions.get(i));
		}
	} 
	
}
class ATMApp{
	public static void main(String args[]){
		Scanner sc=new Scanner(System.in);
		ATM atm=new ATM(5000);
		int attempts=0;
		boolean verified=false;
		while(attempts<3 && !verified){
			System.out.println("Enter your PIN:");
			int enteredPin=sc.nextInt();
			try{
				atm.verifyPin(enteredPin);
				verified=true;
			}
			catch(InvalidPinException e){
				attempts++;
				System.out.println("Error: "+e.getMessage());
				if(attempts==3){
					System.out.println("Too many failed attempts.Your card is Blocked!");
					sc.close();
					return;
				}
			}
		}
		int choice;
		do{
			System.out.println("\n===== ATM Menu =====");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Full Transaction History");
            System.out.println("5. Last N Transactions");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
			try{
				switch(choice){
					case 1:
					       System.out.print("Current Balance: "+atm.checkBalance());
						   break;
				    
					case 2:
					       System.out.print("Enter Amount to deposit: ");
						   int depositAmount=sc.nextInt();
						   atm.deposit(depositAmount);
						   break;
						   
					case 3:
					       System.out.print("Enter amount to withdraw: ");
						   int withdrawAmount=sc.nextInt();
						   atm.withdraw(withdrawAmount);
						   break;
						   
				    case 4:
					      atm.showTransactionHistory();
						  break;
						  
					case 5:
					       System.out.print("Enter number of last transactions to view: ");
						   int n = sc.nextInt();
						   atm.showLastNTransactions(n);
						   break;
						   
					case 6:
					      System.out.println("Thank you for using ATM. Goodbye!");
						  break;
						  
					default:
					      System.out.println("Invalid choice! Try again.");
				}
			}
			catch (InSufficientBalanceException | IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
		}while(choice!=6);
		sc.close();
	}
}
