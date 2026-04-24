package DSA_UI;

import java.util.Optional;
import java.util.Random;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.geometry.Pos;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.scene.control.TextInputDialog;
import javafx.scene.media.MediaView;
import javafx.scene.media.MediaPlayer;
import javafx.scene.control.ButtonType;

public class SudokuPuzzle 
{
	private Button buttons[][]= new Button[9][9];
	private int board[][] = new int[9][9];
	private SuccessVideo win;
	private MediaView mediaView ;
	private MediaPlayer mediaPlayer ;
	private int count=50;
	
	public void start(Stage primaryStage)
	{
		Label gameLabel = new Label("Let's Play Sodoku Puzzle!");
		gameLabel.setAlignment(Pos.CENTER);
		gameLabel.getStyleClass().add("playLabel");
		
		GridPane grid = new GridPane();
		grid.setAlignment(Pos.CENTER);
		grid.setHgap(5);
		grid.setVgap(5);
		
		win = new SuccessVideo();
		mediaView = win.show();
		mediaPlayer = win.getMediaPlayer();
		
		for(int i=0 ; i<9 ; i++)
		{
			for(int j=0 ; j<9 ; j++)
			{
				board[i][j]=' ';
				
				Button btn = new Button(" ");
				btn.setPrefSize(46,46);
				btn.getStyleClass().add("sudogameBtn");
				
				int row=i,col=j ;
				btn.setOnAction(e-> handleMove(primaryStage,btn,row,col));
				
				buttons[i][j]= btn;
				grid.add(btn,j,i);
			}
		}
		
		partialFillBoard();
		
		VBox vbox = new VBox(20,gameLabel,grid);
		vbox.setAlignment(Pos.CENTER);
		vbox.getStyleClass().add("sudokuScene");
		
		StackPane root = new StackPane();
		root.getChildren().addAll(vbox,mediaView);
		
		Scene scene = new Scene(root,1270,650);
		String cssPath = getClass().getResource("/styles/styles.css").toExternalForm();
		scene.getStylesheets().add(cssPath);
		
		primaryStage.setScene(scene);
		primaryStage.setTitle("Sudoku Puzzle");
		primaryStage.show();
	}
	
	private void handleMove(Stage primaryStage,Button btn,int row,int col)
	{
		// when clicked the button, ask the user 
		TextInputDialog dialog = new TextInputDialog();
		dialog.setHeaderText("Enter a number(1-9)");
		
		//TextInputDialog size change--->
		dialog.getDialogPane().setPrefHeight(10);
		dialog.getDialogPane().setPrefWidth(220);
		
		Optional<String> result = dialog.showAndWait();
		
		// inPresent : If a value is present, performs the given action with the value,otherwise does nothing
		result.ifPresent(value -> btn.setText(value));
		
		String strVal = btn.getText();
		int val = Integer.parseInt(strVal);
		
		if(isSafe(row,col,val) & isLimit(val))
		{
			board[row][col] = val;
			count++;
			if(count==81)
			{
				mediaView.setVisible(true);
				mediaPlayer.play();
				
				mediaPlayer.setOnEndOfMedia(()->{
					 mediaView.setVisible(false);
					 mediaPlayer.stop();
					 
					 Platform.runLater(()->{
							showAlertWithBtn(primaryStage,"Game Over","You're win","Do you want to play again or exit");
					 });
				 });
			}
		}
		else if(!isLimit(val))
		{
			board[row][col]=0;
			btn.setText(null);
			showAlert("Wrong Number","Enter a valid Number"," Enter a number from 1 to 9 only.",Alert.AlertType.ERROR);
		}
		else
		{
			board[row][col] = 0;
			btn.setText(null);
			showAlert("Wrong Number","Enter a valid number",val+" is already available" ,Alert.AlertType.ERROR);
		}
	}
	
	private boolean isLimit(int num)
	{
		if(num <= 9) return true;
		else return false;
	}
	
	private boolean isSafe(int row,int col,int val)
	{
		// we need to check row, column , 3*3 sub box 
		// row & col check 
		for(int i=0 ; i<9 ; i++)
		{
			if(board[row][i] == val) return false;
			if(board[i][col] == val) return false;
		}
		
		// sub box check
		// startRow = row - row%3 & startCol = col - col%3
		int startRow = row - row%3 ;
		int startCol = col - col%3 ;
		for(int i=0 ; i<3 ; i++)
		{
			for(int j=0 ;j<3 ; j++)
			{
				if(board[startRow+i][startCol+j] == val) return false;
			}
		}
		return true;
	}
	private void partialFillBoard()
	{
		Random rand = new Random();
		// num = rand.nextInt(9) --->> this gives 0 to 8 .
		// num = rand.nextInt(9)+1 ---->> this gives 1 to 9
		
		for(int i=0 ; i<50 ; i++)
		{
			int row = rand.nextInt(9);
			int col = rand.nextInt(9);
			
			while(true)
			{
				int val = rand.nextInt(9)+1;
				
				if(isSafe(row,col,val))
				{
					board[row][col] = val;
					Button btn = buttons[row][col];
					btn.setText(String.valueOf(val));
					break;
				}
			}
		}
	}
	
	private void showAlert(String title, String msg,String content,Alert.AlertType alt)
	{
		Alert alert = new Alert(alt);
		alert.setTitle(title);
		alert.setHeaderText(msg);
		alert.setContentText(content);
		
		alert.getDialogPane().setPrefHeight(10);
		alert.getDialogPane().setPrefWidth(260);
		
		alert.showAndWait();
	}
	
	private void showAlertWithBtn(Stage primaryStage,String title,String msg,String cont)
	{
		Alert alert = new Alert(Alert.AlertType.NONE);
		alert.setTitle(title);
		alert.setHeaderText(msg);
		alert.setContentText(cont);
		
		alert.getDialogPane().setPrefSize(400, 200);
		alert.getDialogPane().setStyle("-fx-font-size : 13px");
		
		ButtonType playAgain = new ButtonType("Play Again");
		ButtonType exit = new ButtonType("Exit");
		alert.getButtonTypes().addAll(playAgain,exit);
		
		Optional<ButtonType> res = alert.showAndWait();
		
		if(res.isPresent() && res.get()==playAgain)
			resetBoard();
		else
			primaryStage.close();
	}
	
	private void resetBoard()
	{
		for(int i=0 ; i<9 ; i++)
		{
			for(int j=0 ; j<9 ; j++)
			{
				board[i][j] = 0;
				buttons[i][j].setText(null);
			}
		}
	}
	public static void main(String args[])
	{
		Application.launch(args);
	}
}
