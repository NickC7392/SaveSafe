package objects;

import java.math.BigDecimal;
import java.time.LocalDate;

public class SavingsGoal {
	
	private int savingsGoalID; //variable stores savingsGoal ID
	private int incomeID; //variable stores income ID
	private BigDecimal amount; //variable stores savingsGoal amount
	private LocalDate date; //variable stores savingsGoal date
	private BigDecimal incomeAmount;
	
	public SavingsGoal(int savingsGoalID,int incomeID, BigDecimal amount, LocalDate date) {
		this.savingsGoalID = savingsGoalID;
		this.incomeID = incomeID;
		this.amount = amount;
		this.date = date;
		
	}
	
	//getters used for saving/retrieving info
	
	public int getSavingsGoalID() {
		return savingsGoalID;
	}
	
	public int getIncomeID() {
		return incomeID;
	}
	
	public BigDecimal getAmount() {
		return amount;
	}
	
	public LocalDate getDate() {
		return date;
	}
	
	public  BigDecimal getIncomeAmount() {
		return incomeAmount;
	}
	
	//setters used for updating existing info
	
	public void setIncomeID(int incomeID) {
		this.incomeID = incomeID;
	}
	
	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}
	
	public void setDate(LocalDate date) {
		this.date = date;
	}
	
	public void setIncomeAmount(BigDecimal incomeAmount) {
		this.incomeAmount = (incomeAmount);
	}

}

