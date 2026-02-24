package Atm;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class AtmImplementation implements AtmInterface{

	Main m=new Main();
	Map<Double,String> ministat=new HashMap<>();
	public void viewbalance() {
		System.out.println("AvilableBalance :"+m.getBalance());
	}

	public void depositAmount(double depositAmount) {
		System.out.println("deposited amount :"+depositAmount);
		m.setBalance(m.getBalance()+depositAmount);
		ministat.put(depositAmount, "deposit successfully");
	}

	public void WithdrawAmount(double WithdrawAmount) {
		if(WithdrawAmount%500==0) {
			if(WithdrawAmount<=m.getBalance()) {
				System.out.println("collect the cash"+WithdrawAmount);
				m.setBalance(m.getBalance()-WithdrawAmount);
				ministat.put(WithdrawAmount, "Amount Withdrawn");
				viewbalance();
				
				
			}else {
				System.out.println("Insufficient Balance");
			}
		}else {
			System.out.println("Enter the amount interms of 500 only");
		}
		
	}

	public void ViewMinistatement() {
		Set<Double> set =ministat.keySet();
		for(Double d:set) {
			System.out.println(d+"="+ministat.get(d));
		}
	}

}
