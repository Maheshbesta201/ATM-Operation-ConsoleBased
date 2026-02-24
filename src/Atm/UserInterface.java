package Atm;

import java.util.Scanner;

public class UserInterface {

	private static int status;
	public static void main(String[] args) {
		AtmImplementation impl=new AtmImplementation();
		Scanner sc=new Scanner(System.in);
		int atmnum=123456;
		int atmpin=1234;
		System.out.println("ENTER ATM NUMBER");
		int a=sc.nextInt();
		System.out.println("ENTER ATM PIN");
		int b=sc.nextInt();
		if(atmnum==a && atmpin==b) {
			while(true) {
			System.out.println(" 1.ViewBalance\n 2.WithdrawAmount\n 3.DepositAmount\n 4.ViewMiniStatement\n 5.Exit");
			System.out.println("Enter the choice : ");
			int ch=sc.nextInt();
			if(ch==1) {
				impl.viewbalance();
			}else if(ch==2) {
				System.out.println("Enter withdraw amount :");
				int wa=sc.nextInt();
				impl.WithdrawAmount(wa);
			}else if(ch==3) {
				System.out.println("Enter deposit amount");
				int da=sc.nextInt();
				impl.depositAmount(da);
			}else if(ch==4) {
				impl.ViewMinistatement();
			}else if(ch==5) {
				System.out.println("collect your ATM card \n Thank you");
				System.exit(status);
			}
			}
		}else {
			System.out.println("Enter correct atmnumber and atmpin");
		}
		sc.close();
	}

}
