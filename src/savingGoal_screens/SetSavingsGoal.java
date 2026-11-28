package savingGoal_screens;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.time.LocalDate;

import UserFeedback.AlertMessages;
import database.IncomeDB;
import database.SavingsGoalDB;
import javafx.collections.FXCollections;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.Pane;
import javafx.scene.shape.Line;
import javafx.scene.text.Font;
import objects.Income;
import objects.SavingsGoal;

public class SetSavingsGoal {
	
	private Pane layout;
	
	private Label pageTitle;
	private Label pageName;
	private Label pageInstruction;
	private Label savingsAmount;
	private Label date;
	private Label dollarSign;
	private Label incomeTableLabel;
	
	private Line separator;
	
	private TextField savingsField;
	
	private DatePicker savingsDate;
	
	private Button setSavings;
	private Button returnHome;
	
	private TableView<Income> incomeTable;
	
	
	public SetSavingsGoal() {
		
		//Layout
		layout = new Pane();
		//Styling
		layout.setStyle("-fx-background-color: #123D2A;");
		
		//Title for page label
		pageTitle = new Label("Add Savings Goal");
		//Styling
		pageTitle.setFont(new Font(70));
		pageTitle.setPrefWidth(1200); //set width to whole screen
		pageTitle.setAlignment(Pos.CENTER); //align within whole screens width
		pageTitle.setStyle("-fx-text-fill: GOLDENROD; -fx-font-weight: BOLD;");
		
		//page name label (top right)
		pageName = new Label("Savings Goal");
		//Styling
		pageName.setFont(new Font(25));
		pageName.setStyle("-fx-text-fill: DARKSEAGREEN");
		pageName.setPrefWidth(1200); //set screenName box to width of whole window
		pageName.setAlignment(Pos.TOP_RIGHT); //move to top right of that width
		pageName.setLayoutX(-40); //make incremental adjustments
		pageName.setLayoutY(20); // ^^	
		
		//Separation line
		separator = new Line(30,110,1170,110); //(x start, y start, x end, y end)
		//Styling
		separator.setStyle("-fx-stroke: WHITE"); //makes line white
		
		//Enter income details label
		pageInstruction = new Label("Enter Savings Goal Details");
		//Styling
		pageInstruction.setLayoutY(160); // y coordinate
		pageInstruction.setPrefWidth(1200); // set width to whole screen
		pageInstruction.setAlignment(Pos.CENTER); //align within whole screens width
		pageInstruction.setStyle("-fx-font-size: 35px;" + 
								 "-fx-text-fill: WHITE;" + 
								 "-fx-font-weight: BOLD;");
		
		//Savings amount label
		savingsAmount = new Label("Savings Goal Amount:");
		//Styling
		savingsAmount.setLayoutX(150); //x coordinate
		savingsAmount.setLayoutY(260); //y coordinate
		savingsAmount.setStyle("-fx-font-size: 25px;" +
							  "-fx-text-fill: DARKSEAGREEN;");	
		
		//Saving amount text field
		savingsField = new TextField();
		savingsField.setPromptText("0.00");
		//Styling
		savingsField.setFocusTraversable(false); //make it so text field is not selected by default
		savingsField.setAlignment(Pos.CENTER); //set text to center of TextField
		savingsField.setPrefSize(400, 75); //size of text field
		savingsField.setLayoutX(150); //x coordinate
		savingsField.setLayoutY(300); //y coordinate
		savingsField.setStyle("-fx-font-size: 25px;" +
							  "-fx-text-fill: BLACK;");
		
		//dollar sign label for income amount text field
		dollarSign = new Label("$");
		//styling
		dollarSign.setLayoutX(160); //x coordinate
		dollarSign.setLayoutY(315); //y coordinate
		dollarSign.setStyle("-fx-font-size: 30px;" +
							"-fx-font-weight: BOLD;" +
							"-fx-text-fill: BLACK;");
		
		//savings goal date label
		date = new Label("Date for Savings Goal:");
		//Styling
		date.setLayoutX(150); //x coordinate
		date.setLayoutY(435); //y coordinate
		date.setStyle("-fx-font-size: 25px;" +
					  "-fx-text-fill: DARKSEAGREEN;");	
				
		//DatePicker
		savingsDate = new DatePicker();
		//Styling
		savingsDate.setPrefSize(400, 75); //size of DatePicker
		savingsDate.getEditor().setAlignment(Pos.CENTER); //centers text  within DatePicker
		savingsDate.setFocusTraversable(false); //make it so text field is not selected by default
		savingsDate.setLayoutX(150); //x coordinate
		savingsDate.setLayoutY(475); //y coordinate
		savingsDate.setStyle("-fx-font-size: 25px;" +
							"-fx-text-fill: BLACK;");	
		
		//label for income table
		incomeTableLabel = new Label("Select Associated Income:");
		//Styling
		incomeTableLabel.setLayoutX(650);
		incomeTableLabel.setLayoutY(260);
		incomeTableLabel.setStyle("-fx-font-size: 25px;" +
								  "-fx-text-fill: DARKSEAGREEN;");
		
		//income table for selection
		incomeTable = new TableView<Income>();
		
		//Amount column
		TableColumn<Income, BigDecimal> amountColumn = new TableColumn<>("Amount($)");
		amountColumn.setCellValueFactory(new PropertyValueFactory<>("amount"));
		//Styling
		amountColumn.setPrefWidth(200);
		amountColumn.setStyle("-fx-alignment: CENTER;" +
							  "-fx-font-size: 20px;" +
							  "-fx-font-weight: BOLD;");
		
		//Date column
		TableColumn<Income, LocalDate> dateColumn = new TableColumn<>("Date");
		dateColumn.setCellValueFactory(new PropertyValueFactory<>("date"));
		//Styling
		dateColumn.setPrefWidth(200);
		dateColumn.setStyle("-fx-alignment: CENTER;" +
							"-fx-font-size: 20px;" +
							"-fx-font-weight: BOLD;");
	
		//add columns to table
		incomeTable.getColumns().addAll(dateColumn, amountColumn);
		
		//Styling
		incomeTable.setPrefSize(400, 250);
		incomeTable.setLayoutX(650);
		incomeTable.setLayoutY(300);
		incomeTable.setStyle("-fx-background-color: #F1EBDD;");
		
		//save savings button
		setSavings = new Button("Set Savings Goal");
		//Styling
		setSavings.setPrefSize(400, 60); //size of saveIncome button
		setSavings.setLayoutX(400); //x coordinate
		setSavings.setLayoutY(590); //y coordinate
		setSavings.setStyle("-fx-font-size: 25px;" +
							"-fx-font-weight: BOLD;" +
							"-fx-text-fill: #123D2A;" +
							"-fx-background-color: GOLDENROD;" +
							"-fx-background-radius: 15px;"); //soft corners for button
		
		//functionality for setSavings button
		setSavings.setOnAction(e -> saveSavings()); 
		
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
		
		layout.getChildren().addAll(pageTitle, separator, savingsField, pageName, setSavings, pageInstruction,
									savingsAmount, date, savingsDate, dollarSign, returnHome, incomeTable, incomeTableLabel);
			
	}
	
	//make layout accessible to application class
	public Pane getLayout() {
		return layout;
	}
	
	//make returnHome button accessible to application class for screen switching
	public Button getReturnHome() {
		return returnHome;
	}
	
	
	//load income records from sql into incomeTable
	public void loadIncomeRecords() {
		
		try {
			//create incomeDB object
			IncomeDB incomeDB = new IncomeDB();
			//retrieve records and populate incomeTable
			incomeTable.setItems(FXCollections.observableArrayList(incomeDB.getAllIncome()));
			//calls getAllIncome from incomeDB
			//converts arraylist to observaleArrayList
			//obserableArrayList to incomeTable
			
		  //catches DB errors
		} catch (SQLException e) {
			//user feedback incase of sql issue
			AlertMessages.showAlert("Unable to retrieve income records.");
			//display DB error details in console
			e.printStackTrace();
			
		}
	}
	
	public void saveSavings() {
		
		try {
			//checks if amount field is empty
			if(savingsField.getText().isEmpty()) {
				//pop up for user feedback
				AlertMessages.showAlert("Please enter a savings goal amount.");
				return;
			}
			//get amount from savingsField
			BigDecimal amount = new BigDecimal(savingsField.getText());
			//get date from datepicker
			LocalDate date = savingsDate.getValue();
			//get selected income record from table
			Income selectedIncome  = incomeTable.getSelectionModel().getSelectedItem();
			
			//checks if amount is > 0
			if(amount.compareTo(BigDecimal.ZERO) <= 0) {
				//pop up for user feedback
				AlertMessages.showAlert("Savings amount must be greater than $0.00.");
				return;	
			}
			//checks if date has been selected
			if (date == null) {
				//pop up for user feedback
				AlertMessages.showAlert("Please select a savings goal date.");
				return;
			}
			//checks if income has been selected from table
			if (selectedIncome == null) {
				//pop up for user feedback
				AlertMessages.showAlert("Please select an associated Income.");
				return;
			}
			//create savingsGoal object using selected incomeID, amount and date
			//0 placeholder: SQL automatically generates ID
			SavingsGoal savingsGoal = new SavingsGoal(0, selectedIncome.getIncomeID(), amount, date);
			//create savingsGoalDB object
			SavingsGoalDB savingsGoalDB = new SavingsGoalDB();
			//save savings goal to DB
			savingsGoalDB.addSavingsGoal(savingsGoal);
			//pop up for successful save
			AlertMessages.showAlert("Savings Goal has been successfully saved.");
			//clear fields
			savingsField.clear();
			savingsDate.setValue(null);
			incomeTable.getSelectionModel().clearSelection();
		  //catches invalid amount
		} catch (NumberFormatException e) {
			//pop up for user feedback
			AlertMessages.showAlert("Please enter a valid savings goal amount.");
		  //catches sql errors
		} catch (SQLException e) {
			//pop up for user feedback
			AlertMessages.showAlert("Unable to save Savings Goal. Please try again.");
			//prints db error details in console
			e.printStackTrace();
			
		}
		
		
	}
	
	
	

	
}
