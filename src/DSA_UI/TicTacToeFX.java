package DSA_UI;

import java.util.Optional;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.layout.GridPane;
import javafx.scene.paint.Color;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.geometry.Pos;
import javafx.scene.layout.VBox;
import javafx.scene.layout.StackPane;
import javafx.scene.media.MediaPlayer;
import javafx.scene.media.MediaView;

public class TicTacToeFX extends Application
{
	 //for the tic-tac-toe game need 3x3 board. that 3x3 UI board can be implemented by three tools.
    // 1. 9 buttons (for each box) 2.3x3 character array is needed (it performs based on the console based)
    // using the console output (like character present) that taken and put into the button.
	// that button can be accessed using the row and column values
	
	private Button buttons[][] = new Button[3][3];
	private char board[][] = new char[3][3];
	private boolean player1Turn = true;
	private String winButtons = "";
	private Scene scene ;
	private SuccessVideo win; 
	private MediaView mediaView;
	private MediaPlayer mediaPlayer;
	
	public void start(Stage primaryStage)
	{
		Label gameLabel = new Label("Let’s Play Tic Tac Toe, Nanba!");
		gameLabel.setAlignment(Pos.CENTER);
		gameLabel.getStyleClass().add("playLabel");
		
		win = new SuccessVideo();
		mediaView = win.show();
		mediaPlayer = win.getMediaPlayer();
		
		GridPane grid = new GridPane();
		grid.setAlignment(Pos.CENTER);
		grid.setHgap(10);
		grid.setVgap(10);

		//Initialize buttons
		for(int i=0 ; i<3 ; i++)
		{
			for(int j=0 ; j<3; j++)
			{
				board[i][j]=' ';
				Button btn = new Button(" ");
				btn.setPrefSize(150, 150);
				btn.getStyleClass().add("gameBtn");
				
				int row=i,col=j ;
				btn.setOnAction(e-> handleMove(primaryStage,btn,row,col));
				
				buttons[i][j] = btn;
				grid.add(btn, j, i);
			}
		}
		
		VBox vbox = new VBox(50,gameLabel,grid);
		vbox.setAlignment(Pos.CENTER);
		vbox.getStyleClass().add("tttScene");
		
		StackPane root = new StackPane();
		root.getChildren().addAll(vbox,mediaView);
		
		scene = new Scene(root,1270,650);
		String cssPath = getClass().getResource("/styles/styles.css").toExternalForm();
		scene.getStylesheets().add(cssPath);
		
		primaryStage.setScene(scene);
		primaryStage.setTitle("Tic Tac Toe");
		primaryStage.show();
	}
	
	private void handleMove(Stage primaryStage,Button btn,int row,int col)
	{
		if(board[row][col] != ' ') return ; // already taken
		
		char symbol = player1Turn? 'X' : 'O' ;
		
		board[row][col] = symbol ;
		btn.setText(String.valueOf(symbol));
		
		if(symbol == 'X')
		btn.setTextFill(Color.BLUE);
		else 
		btn.setTextFill(Color.RED);
		
		if(checkWin(symbol))
		{
			 mediaView.setVisible(true);
			 mediaPlayer.play();
			 
			 mediaPlayer.setOnEndOfMedia(()->{
				 mediaView.setVisible(false);
				 mediaPlayer.stop();
				 
				 Platform.runLater(()->{
						showAlert(primaryStage,1,"Player "+symbol+" wins!");
				 });
			 });
		}
		else if(isDraw())
		{
			showAlert(primaryStage,0,"It's a Draw!");
			resetBoard();
		}
		else // switch turn
			player1Turn =  !player1Turn ;
	}
	
	private boolean checkWin(char symbol)
	{
		for(int i=0 ; i<3 ; i++)
		{
			// row check  00 01 02 , 10 11 12 , 20 21 22
			if(board[i][0]==symbol && board[i][1]==symbol && board[i][2]==symbol) 
			{
				String p = String.valueOf(i);
				winButtons= "r"+p;
				return true;
			}
			// column check
			if(board[0][i]==symbol && board[1][i]==symbol && board[2][i]==symbol)
			{
				String p = String.valueOf(i);
				winButtons= "c"+p;
				return true;
			}
		}
		// diagonal - left 
		if(board[0][0]==symbol && board[1][1]==symbol && board[2][2]==symbol)
		{
			winButtons= "l";
			return true;
		}
	    // diagonal - right
		if(board[0][2]==symbol && board[1][1] == symbol && board[2][0]==symbol)
		{
			winButtons= "t";
			return true;
		}
		
		return false ; 
	}
	
	private boolean isDraw()
	{
		for(int i=0; i<3 ; i++)
		{
			for(int j=0 ; j<3 ; j++)
			{
				if(board[i][j]==' ') return false;
			}
		}
		return true;
	}
	
	private void resetBoard()
	{
		for(int i=0 ; i<3 ; i++)
		{
			for(int j=0 ; j<3 ; j++)
			{
				board[i][j]=' ';
				buttons[i][j].setText(" ");
			}
		}
		player1Turn=true;
	}
	
	private void showAlert(Stage primaryStage,int status,String message)
	{
		Alert alert = new Alert(Alert.AlertType.NONE);
		alert.setTitle("Game Over");
		alert.setHeaderText(message);
		
		Label content = new Label("Do you want to play again or exit?");
		alert.getDialogPane().setContent(content);
		alert.getDialogPane().setPrefSize(400,200);
		alert.getDialogPane().setStyle("-fx-font-size : 13px");

		ButtonType showWin = new ButtonType("Show Winning Line");
		ButtonType playAgain = new ButtonType("Play Again");
		ButtonType exit = new ButtonType("Exit");
		
		if(status == 1)
		    alert.getButtonTypes().addAll(showWin,playAgain,exit);
		else 
			alert.getButtonTypes().addAll(playAgain,exit);
		
		//A container object which may or may not contain a non-null value.
		//If a value is present, isPresent() returns true. If no value is present, 
		//the object is considered empty and isPresent() returns false. 
		Optional<ButtonType> result = alert.showAndWait();
		if(result.isPresent() && result.get() == showWin)
		{
		    showWinningLine(primaryStage);
		}
		else if(result.isPresent() && result.get() == playAgain)
		{
			resetBoard();
		}
		else
		{
			primaryStage.close();
		}
	}
	
	private void showWinningLine(Stage primaryStage)
	{
		char win = winButtons.charAt(0);
		if(win == 'r')
		{
			int row = winButtons.charAt(1)-'0';
			for(int i=0 ; i<3 ; i++)
			{
				Button btn = buttons[row][i];	
				btn.getStyleClass().add("winBtn");
				btn.setText(String.valueOf(board[row][i]));
				btn.setTextFill(board[row][i] == 'X' ? Color.BLUE : Color.RED); 
			}
			
		}
		else if(win == 'c')
		{
			int col = winButtons.charAt(1)-'0';
			for(int i=0; i<3 ; i++)
			{
				Button btn = buttons[i][col];
				btn.getStyleClass().add("winBtn");
				btn.setText(String.valueOf(board[i][col]));
				btn.setTextFill(board[i][col] == 'X' ? Color.BLUE : Color.RED); 
			}
		}
		else if(win == 'l')
		{
			for(int i=0 ;i<3 ; i++)
			{
				Button btn = buttons[i][i];
				btn.getStyleClass().add("winBtn");
				btn.setText(String.valueOf(board[i][i]));
				btn.setTextFill(board[i][i] == 'X' ? Color.BLUE : Color.RED); 
			}
		}
		else
		{
			for(int i=0 ; i<3 ; i++)
			{
				Button btn = buttons[i][2-i];
				btn.getStyleClass().add("winBtn");
				btn.setText(String.valueOf(board[i][2-i]));
				btn.setTextFill(board[i][2-i] == 'X' ? Color.BLUE : Color.RED); 
			}
		}
		
		showAlert(primaryStage,0,"You Seen Winning Lines");
	}
	
	public static void main(String args[])
	{
		Application.launch(args);
	}
}
