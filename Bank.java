import java.util.*;
class Bank {
    private Map<Integer, Long> accounts; // Key = account number, Value = balance
    public Bank(long[] balance) {
        accounts = new HashMap<>();
        for (int i = 0; i < balance.length; i++) {
            accounts.put(i + 1, balance[i]); // 1-indexed accounts
        }
    }

    private boolean validAccount(int account) {
        return accounts.containsKey(account);
    }

    public boolean transfer(int account1, int account2, long money) {
        if (!validAccount(account1) || !validAccount(account2)) return false;
        if (accounts.get(account1) < money) return false;
        accounts.put(account1, accounts.get(account1) - money);
        accounts.put(account2, accounts.get(account2) + money);
		
        return true;
    }

    public boolean deposit(int account, long money) {
        if (!validAccount(account)) return false;
        accounts.put(account, accounts.get(account) + money);
	
        return true;
    }

    public boolean withdraw(int account, long money) {
        if (!validAccount(account) || accounts.get(account) < money) return false;
        accounts.put(account, accounts.get(account) - money);
		
        return true;
    }
	
	
}
class Main{
	public static void main(String arr[]){
		Scanner in=new Scanner(System.in);
		System.out.println("enter the number of accounts:");
		int n=in.nextInt();
		long balance[]=new long[n];
		System.out.println("enter accounts' balance");
		for(int i=0;i<n;i++){
			balance[i]=in.nextLong();
		}
		Bank b=new Bank(balance);
		System.out.println("Do you want to transfer amount:yes-1|no-2");
		int ch=in.nextInt();
		if(ch==1){
		System.out.println("enter transfer details as [from account,to account,money]:");
		int account1=in.nextInt();
		int account2=in.nextInt();
		long money=in.nextLong();
		System.out.println(b.transfer(account1,account2,money));
		}
		System.out.println("Do you want to deposit amount:yes-1|no-2");
		ch=in.nextInt();
		if(ch==1){
		System.out.println("enter deposit details as [to account,money]:");
		int account=in.nextInt();
		long money=in.nextLong();
		System.out.println(b.deposit(account,money));
		}
		System.out.println("Do you want to withdraw amount:yes-1|no-2");
		ch=in.nextInt();
		if(ch==1){
		System.out.println("enter withdraw details as [from account,money]:");
		int account=in.nextInt();
		long money=in.nextLong();
		System.out.println(b.withdraw(account,money));
		}
		
	}
}
			
		
