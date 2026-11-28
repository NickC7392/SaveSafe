package database;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import objects.SavingsGoal;

public class SavingsGoalDB {
	
	private Database db;
	
	public SavingsGoalDB() throws SQLException {
		db = new Database();
	}
	
	public void addSavingsGoal(SavingsGoal savingsGoal) throws SQLException {
		
		//sql statement to insert incomeID, amount & date
		String sql = "INSERT INTO savings_goal (income_id, goal_amount, goal_date) VALUES (?, ?, ?)";
		
		//prepares sql query
		PreparedStatement statement = db.getConnection().prepareStatement(sql);
		
		//sets incomeID to first placeholder
		statement.setInt(1, savingsGoal.getIncomeID());
		//sets amount to second placeholder
		statement.setBigDecimal(2, savingsGoal.getAmount());
		//sets date to third placeholder
		statement.setDate(3, java.sql.Date.valueOf(savingsGoal.getDate()));
		//executes command
		statement.executeUpdate(); //since INSERT adds information use .executeUpdate()
		//closes sql statement
		statement.close();
		//closes db connection
		db.close();
		
	}

}
