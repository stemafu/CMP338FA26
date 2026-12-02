
public class BankAccount implements Runnable{

	private double balance;
	
	public BankAccount() {
		this.balance = 2000;
	}
	
	public BankAccount(double balance) {
		this.balance = balance;
		
	
	}
	
	public synchronized void deposit(double amount) {
		this.balance += amount;
	}
		
	public synchronized void withdraw(double amount) {
		this.balance -= amount;
		
		
	
	}	
	
	
	
	@Override
	public void run() {
		
		
		String name = Thread.currentThread().getName();
		
		
		if(name.equals("deposit")) {
			/*System.out.println("I am about to go to sleep before my deposit");
			try {
				Thread.sleep(20000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			System.out.println("waking up from sleep");*/
			this.deposit(1000);
		}else if(name.equals("withdraw")) {
			this.withdraw(1000);
		}
		
	}
	
	public static void main(String [] args) {
		
		double b = 2000;
		do {
		BankAccount myaccount = new BankAccount();
		
		Thread thread1 = new Thread(myaccount, "deposit");
		
		Thread thread2 = new Thread(myaccount, "withdraw");
		Thread thread3 = new Thread(myaccount, "deposit");
		
		thread1.start();
		thread2.start();
		thread3.start();
		
		
		try {
			thread1.join();
			thread2.join();
			thread3.join();
		}catch(Exception e) {
			System.out.println(e.getMessage());
		}
		b = myaccount.balance;
		System.out.println(b);
		
		}while(b == 3000.0);
	}
	

}
