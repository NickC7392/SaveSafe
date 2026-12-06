package application;

import UserFeedback.AlertMessages;
import financialSummary_screen.FinancialSummary;
import home_screen.MainMenu;
import income_screens.AddIncome;
import income_screens.EditIncome;
import income_screens.ViewIncome;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;
import objects.Income;
import objects.SavingsGoal;
import objects.Transaction;
import savingGoal_screens.EditSavingsGoal;
import savingGoal_screens.SetSavingsGoal;
import savingGoal_screens.ViewSavingsGoal;
import spendingByCategory_screen.SpendingByCategory;
import transaction_screens.AddTransaction;
import transaction_screens.EditTransaction;
import transaction_screens.ViewTransaction;


public class SafeSafeApp extends Application{
	
	public void start(Stage stage) {
		
		
		MainMenu main = new MainMenu();
		AddIncome addIncome = new AddIncome();
		ViewIncome viewIncome = new ViewIncome();
		EditIncome editIncome = new EditIncome();
		AddTransaction addTransaction = new AddTransaction();
		ViewTransaction viewTransaction = new ViewTransaction();
		EditTransaction editTransaction = new EditTransaction();
		SetSavingsGoal setsavings = new SetSavingsGoal();
		ViewSavingsGoal viewSavings = new ViewSavingsGoal();
		EditSavingsGoal editSavings = new EditSavingsGoal();
		FinancialSummary financialSummary = new FinancialSummary();
		SpendingByCategory spendingByCategory = new SpendingByCategory();

		
		//uses getLayout method from MainMenu class to return its pane
		Scene scene = new Scene(main.getLayout(),1200,800);
		
		//####################### INCOME SCREENS NAVIGATION ################################//
		
		//Add Income button in MainMenu; MainMenu -> AddIncome
		main.getAddIncome().setOnAction(e -> {
			scene.setRoot(addIncome.getLayout());
		});
		
		//Return Home button in AddIncome; AddIncome -> MainMenu
		addIncome.getReturnHome().setOnAction(e -> {
			scene.setRoot(main.getLayout());
		});
		
		//View Income button in MainMenu; MainMenu -> ViewIncome
		main.getViewIncome().setOnAction(e -> {
			viewIncome.loadIncomeRecords(); //loads income records to incomeTable every time screen opens
			scene.setRoot(viewIncome.getLayout());
		});
		
		//Return Home button in ViewIncome; ViewIncome -> MainMenu
		viewIncome.getReturnHome().setOnAction(e -> {
			scene.setRoot(main.getLayout());
		});
		
		//Edit button in ViewIncome; ViewIncome -> EditIncome
		viewIncome.getEditButton().setOnAction(e -> {
			//retrieves selected income record from incomeTable in viewIncome
			Income selectedIncome = viewIncome.getSelectedIncome();
			if(selectedIncome == null) {
				AlertMessages.showAlert("Please select an income record to edit.");
				return;
			}
			//loads selected income record from IncomeTable into editIncome screen
			editIncome.setIncome(selectedIncome);
			scene.setRoot(editIncome.getLayout());
			
		});
		
		//Save changes button in EditIncome; EditIncome -> ViewIncome
		//handles saving and returning to viewIncome
		editIncome.getSaveChangesButton().setOnAction(e -> {
			//saves changes and checks if update was successful
			if(editIncome.saveIncomeChanges()) {
				//refreshes incomeTable with updated record
				viewIncome.loadIncomeRecords();
				//returns to viewIncome screen
				scene.setRoot(viewIncome.getLayout());
			}
			
		});
		
		//Cancel button in EditIncome; EditIncome -> ViewIncome
		editIncome.getCancelButton().setOnAction(e -> {
			scene.setRoot(viewIncome.getLayout());
		});
		
		//####################### TRANSACTION SCREENS NAVIGATION ################################//
		
		//Add Transaction button in MainMenu; MainMenu -> AddTransaction
		main.getAddTransaction().setOnAction(e -> {
			scene.setRoot(addTransaction.getLayout());
		});
		
		//Return Home button in AddTransaction; AddTransaction -> MainMenu
		addTransaction.getReturnHome().setOnAction(e -> {
			scene.setRoot(main.getLayout());
		});
		
		//View Transaction button in MainMenu; MainMenu -> ViewTransaction
		main.getViewTransaction().setOnAction(e -> {
			viewTransaction.loadTransactionRecords(); //load transaction records to transactionTable every time screen is opened
			scene.setRoot(viewTransaction.getLayout());
		});
		
		//Return Home button in ViewTransaction; ViewTransaction -> MainMenu
		viewTransaction.getReturnHome().setOnAction(e -> {
			scene.setRoot(main.getLayout());
		});
		
		//Edit button in ViewTransaction; ViewTransaction -> EditTransaction
		viewTransaction.getEditTransaction().setOnAction(e -> {
			//retrieves selectedTransaction from transactionTable inside of ViewTransaction
			Transaction selectedTransaction = viewTransaction.getSelectedTransaction();
			//checks to see if any transaction record has been selected
			if(selectedTransaction == null) {
				AlertMessages.showAlert("Please select a transaction record to edit.");
				return;
			}
			//passes selectedTransaction to EditTransaction method (setTransaction)
			//which fills fields in EditTransaction screen
			editTransaction.setTransaction(selectedTransaction);
			scene.setRoot(editTransaction.getLayout());
		});
		
		//Cancel button in EditTransaction; EditTransaction -> ViewTransaction
		editTransaction.getCancelButton().setOnAction(e -> {
			scene.setRoot(viewTransaction.getLayout());
		});
		//saveChanges button in EditTransaction; EditTransaction -> ViewTransaction
		//handles saving and returning to ViewTransaction
		editTransaction.getSaveChangesButton().setOnAction(e -> {
			//saves changes and checks if update was successful
			if(editTransaction.saveTransactionChanges()) {
				//refreshes transactionTable with updated record
				viewTransaction.loadTransactionRecords();
				//returns to ViewTransaction screen
				scene.setRoot(viewTransaction.getLayout());
			}
		});
		
		//####################### SAVINGSGOAL SCREENS NAVIGATION ################################//
		
		//SetSavings button in MainMenu; MainMenu -> SetSavingsGoal
		main.getSetSavings().setOnAction(e -> {
			setsavings.loadIncomeRecords(); //load income records into table every time screen is opened
			scene.setRoot(setsavings.getLayout());
		});
		
		//ReturnHome button in SetSavingsGoal; SetSavingsGoal -> MainMenu
		setsavings.getReturnHome().setOnAction(e -> {
			scene.setRoot(main.getLayout());
		});
		
		//View Savings Goal button in MainMenu; MainMenu -> ViewSavingsGoal
		main.getViewSavings().setOnAction(e -> {
			viewSavings.loadSavingsGoalRecords(); //load SavingsGoal records into table every time screen opens
			scene.setRoot(viewSavings.getLayout());
		});
		
		//ReturnHome button in ViewSavingsGoal; ViewSavingsGoal -> MainMenu
		viewSavings.getReturnHome().setOnAction(e -> {
			scene.setRoot(main.getLayout());
		});
		
		//EditSavings button in ViewSavingsGoal; ViewSavingsGoal -> EditSavingsGoal
		viewSavings.getEditSavings().setOnAction(e -> {
			//retrieves selectedSavingsGoal from savingsTable inside of ViewSavingsGoal
			SavingsGoal selectedSavingsGoal = viewSavings.getSelectedSavingsGoal();
			//checks to see if any savingsGoal record has been selected
			if(selectedSavingsGoal == null) {
				AlertMessages.showAlert("Please select a savings goal to edit.");
				return;
			}
			//passes selectedSavingsGoal to EditSavingsGoal method (setSavingsGoal)
			//which fills fields in EditSavingsGoal screeb
			editSavings.setSavingsGoal(selectedSavingsGoal);
			scene.setRoot(editSavings.getLayout());
		});
		
		//Cancel button in EditSavingsGoal; EditSavingsGoal -> ViewSavingsGoal
		editSavings.getCancelButton().setOnAction(e -> {
			scene.setRoot(viewSavings.getLayout());
		});
		//saveChanges button in EditSavingsGoal; EditSavingsGoal -> ViewSavingsGoal
		//handles saving and returning to ViewSavingsGoal 
		editSavings.getSaveChanges().setOnAction(e -> {
			//saves changes and checks if update was successful
			if(editSavings.saveSavingsGoalChanges()) {
				//refreshes savingsGoal table with updated record
				viewSavings.loadSavingsGoalRecords();
				//returns to ViewSavingsGoal screen
				scene.setRoot(viewSavings.getLayout());
			}
			
		});
		
		//####################### FINANCIALSUMMARY SCREEN NAVIGATION ################################//
		
		//financialSummary button in MainMenu; MainMenu -> FinancialSummary
		main.getFinancialSummary().setOnAction(e -> {
			financialSummary.setTotalIncome(); //sets total income
			financialSummary.setTotalExpenses(); //sets total expens
			financialSummary.setTotalSavings(); //sets total savings
			financialSummary.setAvailableBalance(); //sets available balance
			scene.setRoot(financialSummary.getLayout());
		});
		
		//returnHome button in FinancialSummary; FinancialSummary -> MainMenu
		financialSummary.getReturnHome().setOnAction(e -> {
			scene.setRoot(main.getLayout());
		});
		
		//####################### SPENDINGBYCATEGORY SCREEN NAVIGATION ################################//
		
		//spendingByCategory button in MainMenu; MainMenu -> SpendingByCategory
		main.getSpendingByCategory().setOnAction(e -> {
			scene.setRoot(spendingByCategory.getLayout());
		});
		
		//returnHome button in SpendingByCategory; SpendingByCategory -> MainMenu
		spendingByCategory.getReturnHome().setOnAction(e -> {
			scene.setRoot(main.getLayout());
		});
		
		
		
		
		
		
		//sets scene to be displayed inside stage
		stage.setScene(scene);
		stage.show();

	}
	
	//launches application
	public static void main(String[] args) {
		launch(args);
	}


}
