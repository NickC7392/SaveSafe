package savingGoal_screens;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.time.LocalDate;

import UserFeedback.AlertMessages;
import database.SavingsGoalDB;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.Pane;
import javafx.scene.shape.Line;
import javafx.scene.text.Font;
import objects.Income;
import objects.SavingsGoal;

public class EditSavingsGoal {
	
	private Pane layout;
	
	private Label pageTitle;
	private Label pageName;
	private Label pageInstruction;
	private Label editAmount;
	private Label editDate;
	private Label dollarSign;
	
	private Line separator;
	
	private TextField savingsField;
	private DatePicker savingsDate;
	
	private Button saveChanges;
	private Button cancel;
	
	private SavingsGoal selectedSavingsGoal;
	
	
	
	public EditSavingsGoal() {
		
		//layout
		layout = new Pane();
		//styling
		layout.setStyle("-fx-background-color: #123D2A;");
		
		//page title label
		pageTitle = new Label("Edit Savings Goal");
		//Styling
		pageTitle.setFont(new Font(70));
		pageTitle.setPrefWidth(1200); //set width to whole screen
		pageTitle.setAlignment(Pos.CENTER); //align within whole screens width
		pageTitle.setStyle("-fx-text-fill: GOLDENROD; -fx-font-weight: BOLD;");
		
		//page name label (top right)
		pageName = new Label("Savings Goal");
		//styling
		pageName.setFont(new Font(25));
		pageName.setStyle("-fx-text-fill: DARKSEAGREEN");
		pageName.setPrefWidth(1200); //set screenName box to width of whole window
		pageName.setAlignment(Pos.TOP_RIGHT); //move to top right of that width
		pageName.setLayoutX(-40); //make incremental adjustments
		pageName.setLayoutY(20); // ^^
		
		//separator line
		separator = new Line(30,110,1170,110); //(x start, y start, x end, y end)
		//Styling
		separator.setStyle("-fx-stroke: WHITE"); //makes line white
		
		//page instruction label
		pageInstruction = new Label("Update Selected Savings Goal Record:");
		//styling
		pageInstruction.setLayoutY(160); // y coordinate
		pageInstruction.setPrefWidth(1200); // set width to whole screen
		pageInstruction.setAlignment(Pos.CENTER); //align within whole screens width
		pageInstruction.setStyle("-fx-font-size: 35px;" + 
								 "-fx-text-fill: WHITE;" + 
								 "-fx-font-weight: BOLD;");
		
		//edit savings goal label
		editAmount = new Label("Update Savings Goal Amount:");
		//Styling
		editAmount.setLayoutX(400); //x coordinate
		editAmount.setLayoutY(260); //y coordinate
		editAmount.setStyle("-fx-font-size: 25px;" +
							  "-fx-text-fill: DARKSEAGREEN;");	
		
		//savings goal amount text field
		savingsField = new TextField();
		savingsField.setPromptText("selected savings goal will be here"); //TEMPORARY
		//Styling
		savingsField.setFocusTraversable(false); //make it so text field is not selected by default
		savingsField.setAlignment(Pos.CENTER); //set text to center of TextField
		savingsField.setPrefSize(400, 75); //size of text field
		savingsField.setLayoutX(400); //x coordinate
		savingsField.setLayoutY(300); //y coordinate
		savingsField.setStyle("-fx-font-size: 25px;" +
							  "-fx-text-fill: BLACK;");		
		
		//dollar sign label for savings goal amount text field
		dollarSign = new Label("$");
		//styling
		dollarSign.setLayoutX(410); //x coordinate
		dollarSign.setLayoutY(315); //y coordinate
		dollarSign.setStyle("-fx-font-size: 30px;" +
							"-fx-font-weight: BOLD;" +
							"-fx-text-fill: BLACK;");
		
		//edit date label
		editDate = new Label("Update Savings Goal Date:");
		//styling
		editDate.setLayoutX(400); //x coordinate
		editDate.setLayoutY(435); //y coordinate
		editDate.setStyle("-fx-font-size: 25px;" +
							  "-fx-text-fill: DARKSEAGREEN;");	
		
		//date picker for savings goal date
		savingsDate = new DatePicker();
		savingsDate.setPromptText("selected date will be here"); //TEMPORARY
		//Styling
		savingsDate.setFocusTraversable(false); //make it so date picker is not selected by default
		savingsDate.setPrefSize(400, 75); //size of DatePicker
		savingsDate.getEditor().setAlignment(Pos.CENTER); //centers text within DatePicker
		savingsDate.setLayoutX(400); //x coordinate
		savingsDate.setLayoutY(475); //y coordinate
		savingsDate.setStyle("-fx-font-size: 25px;" +
							"-fx-text-fill: BLACK;");
		
		//save changes button
		saveChanges = new Button("Save Changes");
		//styling
		saveChanges.setPrefSize(200, 60); //size of saveIncome button
		saveChanges.setLayoutX(400); //x coordinate
		saveChanges.setLayoutY(600); //y coordinate
		saveChanges.setStyle("-fx-font-size: 25px;" +
							"-fx-font-weight: BOLD;" +
							"-fx-text-fill: #123D2A;" +
							"-fx-background-color: GOLDENROD;" +
							"-fx-background-radius: 15px;"); //soft corners for button		
		
		//cancel button
		cancel = new Button("Cancel");
		//styling
		cancel.setPrefSize(185, 60); //size of cancel button
		cancel.setLayoutX(615); //x coordinate
		cancel.setLayoutY(600); //y coordinate
		cancel.setStyle("-fx-font-size: 25px;" +
						"-fx-font-weight: BOLD;" +
						"-fx-text-fill: WHITE;" +
						"-fx-background-color: #123D2A;" +
						"-fx-border-color: DARKSEAGREEN;" +
						"-fx-border-width: 2px;" +
						"-fx-border-radius: 15px;" + //soft corners for border to match button
						"-fx-background-radius: 15px;"); //soft corners for button
		
		layout.getChildren().addAll(pageTitle, pageName, separator, pageInstruction, editAmount, savingsField,
				editDate, savingsDate, saveChanges, cancel, dollarSign);		
		
	}
	
	//method to make layout accessible to application class
	public Pane getLayout() {
		return layout;
	}
	
	//makes cancel button accessible to application class for screen switching
	//EditSavingsGoal -> ViewSavingsGoal
	public Button getCancelButton() {
		return cancel;
	}
	
	//makes saveChanges button accissible to application class for screen switching & savings changes
	//EditSavingsGoal -> ViewSavingsGoal
	public Button getSaveChanges() {
		return saveChanges;
	}
	
	public void setSavingsGoal(SavingsGoal savingsGoal) {
		//sets selected savingsGoal record
		selectedSavingsGoal = savingsGoal;
		//displays selected savings goal in text field
		savingsField.setText(savingsGoal.getAmount().toString());
		//displaus selected savings date in date picker
		savingsDate.setValue(savingsGoal.getDate());
		
	}
	
	public boolean saveSavingsGoalChanges() {
		
		try {
			//checks if savingsField is empty
			if(savingsField.getText().isEmpty()) {
				//pop up for user feedback
				AlertMessages.showAlert("Please enter a new savings goal amount.");
				return false;
			}
			//retrieves new amount
			BigDecimal amount = new BigDecimal(savingsField.getText());
			//retrieves new date
			LocalDate date = savingsDate.getValue();
			
			//checks if amount is greater than 0
			if(amount.compareTo(BigDecimal.ZERO) <= 0) {
				//pop up for user feedback
				AlertMessages.showAlert("Amount must be greater than $0.00.");
				return false;
			}
			
			//checks if date field is empty
			if(date == null) {
				//pop up for user feedback
				AlertMessages.showAlert("Please select a new savings goal date");
				return false;
			}
			
			//updates selectedSavingsGoal with newly entered info
			selectedSavingsGoal.setAmount(amount);
			selectedSavingsGoal.setDate(date);
			//create savingsGoalDB object
			SavingsGoalDB savingsGoalDB = new SavingsGoalDB();
			//updates selected savingsGoal with newly entered info
			savingsGoalDB.updateSavingsGoal(selectedSavingsGoal);
			//pop up for user feedback
			AlertMessages.showAlert("Savings goal record successfully updated.");
			return true;
			
		  //catches invalid input (ex. abc)
		} catch (NumberFormatException e) {
			//pop up for user feedback
			AlertMessages.showAlert("Please enter a valid savings goal amount.");
			return false;
			
		  //catches DB errors
		} catch (SQLException e) {
			//pop up for user feedback
			AlertMessages.showAlert("Unable to update savings goal record.");
			e.printStackTrace();
			return false;
			
		}
		
	}
	
}

