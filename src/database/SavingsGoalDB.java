package database;

import java.math.BigDecimal;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import objects.SavingsGoal;

public class SavingsGoalDB {
	
	private Database db;
	
	public SavingsGoalDB() throws SQLException {
		db = new Database();
	}
	
	//adds SavingsGoal record to DB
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
	
	//used for updating an existing savingsGoal record
	public void updateSavingsGoal(SavingsGoal savingsGoal) throws SQLException {
		
		//sql statement for editing/updating savingsGoal record
		String sql = "UPDATE savings_goal SET goal_amount = ?, goal_date = ? WHERE goal_id = ?";
		
		PreparedStatement statement = db.getConnection().prepareStatement(sql);
		
		statement.setBigDecimal(1, savingsGoal.getAmount()); //sets goal_amount to 1st placeholder
		statement.setDate(2, java.sql.Date.valueOf(savingsGoal.getDate())); //sets goal_date to 2nd placeholder
		statement.setInt(3, savingsGoal.getSavingsGoalID()); //sets goal_id to 3rd placeholder
		
		statement.executeUpdate(); //since UPDATE adds info use executeUpdate
		statement.close(); //close statement
		db.close(); //close DB connection
		
	}
	
	//used for retrieving all SavingsGoal records from DB for viewing in ViewSavingsGoal screen
	public ArrayList<SavingsGoal> getAllSavingsGoal() throws SQLException {
		
		//ArrayList to store SavingsGoal records
		ArrayList<SavingsGoal> savingsGoalList = new ArrayList<>();
		
		//sql statement for retrieving SavingsGoal records
		//ORDER BY goal_id DESC so that newest record is at top of table
		//JOIN allows retrieval of income_id to associate SavingsGoal with
		String sql = "SELECT * FROM savings_goal JOIN income USING (income_id) ORDER BY goal_id DESC";
		
		//prepares sql query
		PreparedStatement statement = db.getConnection().prepareStatement(sql);
		//execute query
		ResultSet results = statement.executeQuery();
		
		//loop through SavingsGoal records
		while(results.next()) {
			
			int savingsID = results.getInt("goal_id");//retrieve goal_id
			int incomeID = results.getInt("income_id");//retrieve income_id
			BigDecimal amount = results.getBigDecimal("goal_amount");//retrieve goal_amount
			LocalDate date = results.getDate("goal_date").toLocalDate();//retrieve goal_date
			BigDecimal incomeAmount = results.getBigDecimal("income_amount"); //retrieves income_amount
			
			//create new SavingsGoal object with retrieved info
			SavingsGoal savingsGoal = new SavingsGoal(savingsID, incomeID, amount, date);
			//sets associated income amount
			savingsGoal.setIncomeAmount(incomeAmount);
			//add newly created object to ArrayList
			savingsGoalList.add(savingsGoal);
		}
		
		results.close();//close resultset
		statement.close();//close statement
		db.close();//close DB connection
		return savingsGoalList;//return ArrayList containing SavingsGoal record(s)
		
	}
	
	//used for deleting selected savingsGoal records from ViewSavingsGoal screen
	public void deleteSavingsGoal(int savingsID) throws SQLException {
		//sql query for deleting savingsGoal records
		String sql = "DELETE FROM savings_goal WHERE goal_id = ?";
		//prepares sql query
		PreparedStatement statement = db.getConnection().prepareStatement(sql);
		//sets savingsID to first placeholder
		statement.setInt(1, savingsID);
		statement.executeUpdate(); //since DELETE removes record use .executeUpdate()
		//close statement
		statement.close();
		//close DB connection
		db.close();
		
	}
	
	//used for calculating total savings goals
	//used for FinancialSummary screen
	public BigDecimal getTotalSavings() throws SQLException {
		
		//sql statement for calculating total savings from all savings goal records
		String sql = "SELECT SUM(goal_amount) AS total_savings FROM savings_goal";
		//prepares sql query
		PreparedStatement statement = db.getConnection().prepareStatement(sql);
		//executes query
		ResultSet results = statement.executeQuery();
		
		//retrieves calculated total savings
		results.next();
		BigDecimal totalSavings = results.getBigDecimal("total_savings");
		
		//checks if total expenses = null
		if(totalSavings == null) {
			//sets amount = 0 instead of null
			totalSavings = BigDecimal.ZERO;
		}
		
		//close resultset
		results.close();
		//close statement
		statement.close();
		//close DB connection
		db.close();
		
		//return total savings goals
		return totalSavings;
		
		
	}

}
