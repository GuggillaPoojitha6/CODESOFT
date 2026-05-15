import java.util.*;
class Bank{
	String name;
	double balance;
	Bank(String name,double balance){
		this.name=name;
		this.balance=balance;
	}
	void withdrawal(double amount){
		if(balance>500){
			if(balance>amount){
				balance=balance-amount;
				System.out.println("Please collect your cash");
			}
			else{
				System.out.println("No sufficient Money");
				//System.out.println("balance: " + balance);
			}			
		}
		else{
			System.out.println("Your Account has Minimum balance No withdrawal can be done");
			//System.out.println("balance: " + balance);
		}
	}
	void deposite(double amount){
		balance=balance+amount;
		System.out.println("Amount Deposited Successfully");
	}
	void checkbalance(){
		System.out.println("Balance: " + balance);
	}
	void getdetails(){
		System.out.println("Name: " + name);
		System.out.println("balance: " + balance);
	}
}
class Atm{
	Bank account;
	Atm(Bank account){
		this.account=account;
	}
	void show(){
		System.out.println("");
		System.out.println("====WellCome to Atm====");
		System.out.println("Choose options to perform operations");
		System.out.println("1. Deposite");
		System.out.println("2. Withdrawal");
		System.out.println("3. Check balance");
		System.out.println("4. Show account details");
		System.out.println("5. Stop");
		System.out.println("Enter your choice: ");
	}
	void operations(int option){
		Scanner sc = new Scanner(System.in);
		
		if(option==1){
			System.out.println("Enter deposite Amount");
			double dpcash=sc.nextDouble();
			if(dpcash>0){
				account.deposite(dpcash);
			}
			else{
				System.out.println("Please enter valid Amount");
			}
		}
		else if(option ==2){
			System.out.println("Enter deposite Amount");
			double wdcash=sc.nextDouble();
			if(wdcash>=0){
				account.withdrawal(wdcash);
			}
			else{
				System.out.println("Please enter valid Amount");
			}
		}
		else if(option ==3){
			account.checkbalance();
		}
		else if(option==4){
			account.getdetails();
		}
		else{
			System.out.println("Please choose valid option");
		}
	}
}
class Main{
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		Bank user=new Bank("pooju" , 5000);
		Atm atm=new Atm(user);
		while(true){
			atm.show();
			int option =sc.nextInt();
			if(option==5){
				System.out.println("Thank you");
				break;
			}
			atm.operations(option);
		}
	}
}