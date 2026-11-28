package objects;

import java.math.BigDecimal;
import java.time.LocalDate;

public class SavingsGoal {
	
	private int savingsGoalID;
	private int incomeID;
	private BigDecimal amount;
	private LocalDate date;
	
	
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

}
