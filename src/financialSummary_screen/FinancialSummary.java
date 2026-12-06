package financialSummary_screen;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.text.NumberFormat;
import java.util.Locale;

import UserFeedback.AlertMessages;
import database.IncomeDB;
import database.SavingsGoalDB;
import database.TransactionDB;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Line;
import javafx.scene.text.Font;

public class FinancialSummary {
	
	private Pane layout;
	
	private Label pageTitle;
	private Label pageName;
	private Label pageInstruction;
	
	private Label totalIncomeLabel;
	private Label totalIncome;
	
	private Label totalExpensesLabel;
	private Label totalExpenses;
	
	private Label totalSavingsGoalLabel;
	private Label totalSavingsGoal;
	
	private Label availableBalanceLabel;
	private Label availableBalance;
	
	private Label savingsGoalStatus;
	
	private Line separator;
	private Line separator2;
	
	private Button returnHome;
	
	public FinancialSummary() {
		
		//Lyout
		layout = new Pane();
		//Styling
		layout.setStyle("-fx-background-color: #123D2A;");
		
		//Title for page label
		pageTitle = new Label("Financial Summary");
		//Styling
		pageTitle.setFont(new Font(70));
		pageTitle.setPrefWidth(1200); //set width to whole screen
		pageTitle.setAlignment(Pos.CENTER); //align within whole screens width
		pageTitle.setStyle("-fx-text-fill: GOLDENROD; -fx-font-weight: BOLD;");
		
		//page name label (top right)
		pageName = new Label("Overview");
		//Styling
		pageName.setFont(new Font(25));
		pageName.setStyle("-fx-text-fill: DARKSEAGREEN");
		pageName.setPrefWidth(1200); //set screenName box to width of whole window
		pageName.setAlignment(Pos.TOP_RIGHT); //move to top right of that width
		pageName.setLayoutX(-40); //make incremental adjustments
		pageName.setLayoutY(20); // ^^
		
		//page instruction label
		pageInstruction = new Label("View Overall Financial Status");
		//Styling
		pageInstruction.setLayoutY(120); // y coordinate
		pageInstruction.setPrefWidth(1200); // set width to whole screen
		pageInstruction.setAlignment(Pos.CENTER); //align within whole screens width
		pageInstruction.setStyle("-fx-font-size: 35px;" + 
								 "-fx-text-fill: WHITE;" + 
								 "-fx-font-weight: BOLD;");
		
		//Separation line
		separator = new Line(30,210,1170,210); //(x start, y start, x end, y end)
		//Styling
		separator.setStyle("-fx-stroke: WHITE;" +
						   "-fx-stroke-width: 2px;"); //makes line white
		
		//Separation line 2
		separator2 = new Line(30, 390, 1170, 390);
		//Styling
		separator2.setStyle("-fx-stroke: WHITE;" +
							"-fx-stroke-width: 2px;"); //makes line white
		
		//total income label
		totalIncomeLabel = new Label("Total Income:");
		//Styling
		totalIncomeLabel.setPrefWidth(300);
		totalIncomeLabel.setAlignment(Pos.CENTER);
		totalIncomeLabel.setLayoutX(75);
		totalIncomeLabel.setLayoutY(250);
		totalIncomeLabel.setStyle("-fx-font-size: 30px;" +
								  "-fx-font-weight: BOLD;" +
								  "-fx-text-fill: DARKSEAGREEN;");
		
		//total income
		totalIncome = new Label("$0.00");
		//Styling
		totalIncome.setPrefWidth(300);
		totalIncome.setAlignment(Pos.CENTER);
		totalIncome.setLayoutX(75);
		totalIncome.setLayoutY(300);
		totalIncome.setStyle("-fx-font-size: 40px;" +
							 "-fx-font-weight: BOLD;" +
							 "-fx-text-fill: GOLDENROD;");
		
		
		//total expenses label
		totalExpensesLabel = new Label("Total Expenses:");
		//Styling
		totalExpensesLabel.setPrefWidth(300);
		totalExpensesLabel.setAlignment(Pos.CENTER);
		totalExpensesLabel.setLayoutX(450);
		totalExpensesLabel.setLayoutY(250);
		totalExpensesLabel.setStyle("-fx-font-size: 30px;" +
									"-fx-font-weight: BOLD;" +
									"-fx-text-fill: DARKSEAGREEN;");
		
		//total expenses
		totalExpenses = new Label();
		//Styling
		totalExpenses.setPrefWidth(300);
		totalExpenses.setAlignment(Pos.CENTER);
		totalExpenses.setLayoutX(450);
		totalExpenses.setLayoutY(300);
		totalExpenses.setStyle("-fx-font-size: 40px;" +
							   "-fx-font-weight: BOLD;" +
							   "-fx-text-fill: #A94442;");
		
		//total savings goal label
		totalSavingsGoalLabel = new Label("Total Savings Goals:");
		//Styling
		totalSavingsGoalLabel.setPrefWidth(300);
		totalSavingsGoalLabel.setAlignment(Pos.CENTER);
		totalSavingsGoalLabel.setLayoutX(825);
		totalSavingsGoalLabel.setLayoutY(250);
		totalSavingsGoalLabel.setStyle("-fx-font-size: 30px;" +
									   "-fx-font-weight: BOLD;" +
									   "-fx-text-fill: DARKSEAGREEN;");
		
		//total savings goal
		totalSavingsGoal = new Label();
		//Styling
		totalSavingsGoal.setPrefWidth(300);
		totalSavingsGoal.setAlignment(Pos.CENTER);
		totalSavingsGoal.setLayoutX(825);
		totalSavingsGoal.setLayoutY(300);
		totalSavingsGoal.setStyle("-fx-font-size: 40px;" +
								  "-fx-font-weight: BOLD;" +
								  "-fx-text-fill: GOLDENROD;");
		
		//return home button
		returnHome = new Button("Return Home");
		//Styling
		returnHome.setPrefSize(400, 60);
		returnHome.setLayoutX(400);
		returnHome.setLayoutY(680);
		returnHome.setStyle("-fx-font-size: 25px;" +
						"-fx-font-weight: BOLD;" +
						"-fx-text-fill: WHITE;" +
						"-fx-background-color: #123D2A;" +
						"-fx-border-color: DARKSEAGREEN;" +
						"-fx-border-width: 2px;" +
						"-fx-border-radius: 15px;" + //soft corners for border to match button
						"-fx-background-radius: 15px;"); //soft corners for button);
		
		//available balance label
		availableBalanceLabel = new Label("Available Balance:");
		//Styling
		availableBalanceLabel.setPrefWidth(600);
		availableBalanceLabel.setAlignment(Pos.CENTER);
		availableBalanceLabel.setLayoutX(300);
		availableBalanceLabel.setLayoutY(450);
		availableBalanceLabel.setStyle("-fx-font-size: 30px;" +
									   "-fx-font-weight: BOLD;" +
									   "-fx-text-fill: DARKSEAGREEN;");
		
		
		//available balance
		availableBalance = new Label();
		//Styling
		availableBalance.setPrefWidth(600);
		availableBalance.setAlignment(Pos.CENTER);
		availableBalance.setLayoutX(300);
		availableBalance.setLayoutY(505);
		availableBalance.setStyle("-fx-font-size: 50px;" +
								  "-fx-font-weight: BOLD;" +
								  "-fx-text-fill: GOLDENROD;");
		
		//savings goal status label
		savingsGoalStatus = new Label();
		//styling
		savingsGoalStatus.setPrefWidth(600);
		savingsGoalStatus.setAlignment(Pos.CENTER);
		savingsGoalStatus.setLayoutX(300);
		savingsGoalStatus.setLayoutY(590);
				
		
		layout.getChildren().addAll(pageTitle, pageName, separator, totalIncomeLabel, totalExpensesLabel, totalSavingsGoalLabel,
									totalIncome, totalExpenses, totalSavingsGoal, separator2, pageInstruction, returnHome,
									availableBalanceLabel,availableBalance, savingsGoalStatus);
		
		
		
		
	}
	
	//makes layout accssible to application class for screen switching
	public Pane getLayout() {
		return layout;
	}
	
	//makes returnHome button accessible to application class for screen switching
	public Button getReturnHome() {
		return returnHome;
	}
	
	//sets total income label with total income amount from DB
	public void setTotalIncome() {
		
		try {
			//create IncomeDB object
			IncomeDB incomeDB = new IncomeDB();
			//retrieve total income from DB
			BigDecimal total = incomeDB.getTotalIncome();
			//format total income as currency
			NumberFormat currency = NumberFormat.getCurrencyInstance(Locale.US);
			//display total income in totalIncome label
			totalIncome.setText(currency.format(total));
			
		  //catch DB errors
		} catch (SQLException e) {
			//pop up for user feedback
			AlertMessages.showAlert("Unable to retrieve total income.");
			//display error details in console
			e.printStackTrace();
			
		}
		
	}
	
	//sets total expenses label with total expense amount from DB
	public void setTotalExpenses() {
		
		try {
			//create TransactionDB object
			TransactionDB transactionDB = new TransactionDB();
			//retrieve total expenses from DB
			BigDecimal total = transactionDB.getTotalExpenses();
			//format total expenses as currency
			NumberFormat currency = NumberFormat.getCurrencyInstance(Locale.US);
			//display total expenses in totalExpenses label
			totalExpenses.setText(currency.format(total));
		
		  //catch DB errors
		} catch (SQLException e) {
			//pop up for user feedback
			AlertMessages.showAlert("Unable to retrieve total expenses");
			//display error details in console
			e.printStackTrace();
			
		}
		
	}
	
	//sets totalSavingsGoal label with total savings amount from DB
	public void setTotalSavings() {
		
		try {
			//create SavingsGoalDB object
			SavingsGoalDB savingsGoalDB = new SavingsGoalDB();
			//retrieve total savings from DB
			BigDecimal total = savingsGoalDB.getTotalSavings();
			//format total savings as currency
			NumberFormat currency = NumberFormat.getCurrencyInstance(Locale.US);
			//display total savings in totalSavingsGoal label
			totalSavingsGoal.setText(currency.format(total));
			
		  //catch DB errors
		} catch (SQLException e) {
			//pop up for user feedback
			AlertMessages.showAlert("Unable to retrieve total savings.");
			//display error details in console
			e.printStackTrace();
			
		}
		
	}
	
	//sets availableBalance label with balance calculated from DB (balance = income - savings goal - expenses)
	public void setAvailableBalance() {
		
		try {
			//Income DB object
			IncomeDB incomeDB = new IncomeDB();
			//Get total for all income records
			BigDecimal income = incomeDB.getTotalIncome();
			//TransactionDB object
			TransactionDB transactionDB = new TransactionDB();
			//Get total expenses from transaction records
			BigDecimal expenses = transactionDB.getTotalExpenses();
			//SavingsGoalDB object
			SavingsGoalDB savingsGoalDB = new SavingsGoalDB();
			//Get total for all savings goal records
			BigDecimal savings = savingsGoalDB.getTotalSavings();
			//calculate available balance
			BigDecimal balance = income.subtract(savings).subtract(expenses);
			//format balance as currency
			NumberFormat currency = NumberFormat.getCurrencyInstance(Locale.US);
			//display balance in availableBalance label
			availableBalance.setText(currency.format(balance));
			
			//when no income, savingsGoal or transaction records have been saved:
			if(income.compareTo(BigDecimal.ZERO) == 0 &&
			   savings.compareTo(BigDecimal.ZERO) == 0 &&
			   expenses.compareTo(BigDecimal.ZERO) == 0) {
				//displays default savings goal status
				savingsGoalStatus.setText("No Financial Records in System");
				savingsGoalStatus.setStyle("-fx-font-size: 25px;" +
										   "-fx-font-weight: BOLD;" +
										   "-fx-text-fill: WHITE;");
			
			//checks if any savings goals have been set
			} else if(savings.compareTo(BigDecimal.ZERO) == 0) {
				//displays savings goal status as no savings goals set
				savingsGoalStatus.setText("No Savings Goals Set");
				savingsGoalStatus.setStyle("-fx-font-size: 25px;" +
										   "-fx-font-weight: BOLD;" +
										   "-fx-text-fill: WHITE;");
				
				
			//checks if available available balance is positive
			} else if(balance.compareTo(BigDecimal.ZERO) > 0) {
				//displays savings goal status as on track
				savingsGoalStatus.setText("Savings Goals: On Track!");
				savingsGoalStatus.setStyle("-fx-font-size: 25px;" +
										   "-fx-font-weight: BOLD;" +
										   "-fx-text-fill: LAWNGREEN;");
			
			//checks if available balance is zero
			} else if (balance.compareTo(BigDecimal.ZERO) == 0) {
				//displays savings goal status as as risk
				savingsGoalStatus.setText("Savings Goals: At Risk!");
				savingsGoalStatus.setStyle("-fx-font-size: 25px;" +
										   "-fx-font-weight: BOLD;" +
										   "-fx-text-fill: GOLDENROD;");
			
			//checks if balance is negative
			} else {
				//displays savings goal status as below target
				savingsGoalStatus.setText("Savings Goals: Below Target!");
				savingsGoalStatus.setStyle("-fx-font-size: 25px;" +
										   "-fx-font-weight: BOLD;" +
										   "-fx-text-fill:  #A94442;");
				
			}
		  //catch DB errors
		} catch (SQLException e) {
			//pop up for user feedback
			AlertMessages.showAlert("Unable to calculate available balance.");
			//display error details in console
			e.printStackTrace();
			
		}
		
		
	}
}
