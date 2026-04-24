package DSA_UI;

import java.util.Optional;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.stage.Stage;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.layout.VBox;
import javafx.scene.media.MediaPlayer;
import javafx.scene.media.MediaView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.StackPane;
import javafx.geometry.Insets;	
import javafx.scene.image.*;

public class NQueens 
{
	private Button buttons[][];
	private char board[][];
	private SuccessVideo win; 
	private MediaView mediaView;
	private MediaPlayer mediaPlayer;
// it will helps to show the alert that is - when there is no choice to place the last queen in the board.that place the user 
// tries all the ways in that particular row after will show that message, for that reason for each row,show that message.
	public void start(Stage primaryStage)
	{
		Label gameLabel = new Label("Let's Play Queens Placing Game!!");
		gameLabel.getStyleClass().add("playLabel");
		
		Label boardLabel = new Label("Choose board choice :");
		boardLabel.getStyleClass().add("boardSize");
		
		ComboBox<String> brdSizes = new ComboBox<>();
		brdSizes.getItems().addAll("4 Queens","5 Queens","6 Queens","8 Queens"); 
		brdSizes.setValue("4 Queens"); 
		
		Button playBtn = new Button("Let's Go");
		Button reset = new Button("Reset");
		Button exit = new Button("Exit");
		
		playBtn.getStyleClass().add("playBtn");
		reset.getStyleClass().add("resetBtn");
		exit.getStyleClass().add("exitBtn");
		
		playBtn.setPrefSize(90,35);
	    reset.setPrefSize(70,35);
		exit.setPrefSize(60,35);
		
		HBox hbox = new HBox(10,playBtn,reset,exit);
		
		GridPane playBoard = new GridPane();
		playBoard.setHgap(5);
		playBoard.setVgap(5);
		
		win = new SuccessVideo();
		mediaView = win.show();
		mediaView.resize(50,50);
		mediaPlayer = win.getMediaPlayer();
		
		VBox vbox = new VBox(18, boardLabel, brdSizes,hbox);
		vbox.setPadding(new Insets(20));
		vbox.setAlignment(Pos.TOP_LEFT);
		vbox.setPrefWidth(240);
		
		VBox boardContainer = new VBox(playBoard);
		boardContainer.setAlignment(Pos.CENTER);
		boardContainer.setPadding(new Insets(20));
		HBox.setHgrow(boardContainer,Priority.ALWAYS);
		
		HBox center = new HBox(30,vbox,boardContainer);
		center.setPadding(new Insets(40));
		center.setAlignment(Pos.CENTER);
		
		StackPane centerPane = new StackPane();
		centerPane.getChildren().addAll(center,mediaView);
		// can't place directly two parts center in borderPane (center,media view) 
		// for that reason, stored in stack and then stored in borderPane.
		BorderPane root = new BorderPane();
		root.setTop(gameLabel);
		BorderPane.setAlignment(gameLabel,Pos.CENTER);
		root.setCenter(centerPane);
		root.getStyleClass().add("queenScene");
		
		Scene scene = new Scene(root,1270,650);
		String cssPath = getClass().getResource("/styles/styles.css").toExternalForm();
		scene.getStylesheets().add(cssPath);
		
		primaryStage.setScene(scene);
		primaryStage.setTitle("NQueen");
		primaryStage.show();

		playBtn.setOnAction(e -> {
		    int n = 4;
		    switch (brdSizes.getValue()) {
		        case "4 Queens": n = 4; break;
		        case "5 Queens": n = 5; break;
		        case "6 Queens": n = 6; break;
		        case "8 Queens": n = 8; break;
		    }

		    showAlert("Board Size Selected", "You chose N = " + n);
		    
		    playBoard.getChildren().clear();  // ****** these three lines - helps to clear any previous size board
		    playBoard.getColumnConstraints().clear();
		    playBoard.getRowConstraints().clear();
		    
		    buttons= new Button[n][n];
			board = new char[n][n];
		    
		    int cellSize = 100;
		    if(n==8)
		    	cellSize = 75;
		    
		    /*
		     The loop only builds the grid (the chess board) once.
             Inside that loop we just attach event handlers → “what to do if this cell is clicked”.
			 Later, when the user clicks, the handler runs:
		     If the click is valid (no attack) → place the queen. 
			 If the click is invalid (attacking position) → show an alert or block it.
		     */
		    for(int i=0 ; i<n ; i++)
		    {
		    	for(int j=0 ; j<n ; j++)
		    	{
		    		Button btn = new Button(" ");
		    		btn.setPrefSize(cellSize, cellSize);
		    		
		    		if((i+j)%2==0) btn.setStyle("-fx-background-color : white; -fx-border-color : black;");
		    		else btn.setStyle("-fx-background-color : lightgray; -fx-border-color : black;");
		    		
		    		int row = i, col=j ;
		    		board[i][j] = '.';
		    		
		    		btn.setOnAction(e1->{
		    			handleClick(primaryStage,row,col,btn,board,buttons,playBoard);
		    		});
		    		
		    		buttons[i][j]= btn;
		    		playBoard.add(btn,j,i);
		    	}
		    }
		});
		
		reset.setOnAction(e->{
			resetBoard(primaryStage,board,buttons,playBoard);
		});
		
		exit.setOnAction(e->{
			primaryStage.close();
		});
		
	}
	private int placedQueens=0;
	private void handleClick(Stage primaryStage,int row,int col,Button btn,char board[][],Button buttons[][],GridPane grid)
	{
		Image queenImg = new Image(getClass().getResource("/Icons/queen.png").toExternalForm());
		
		if(isSafe(row,col,board.length,board))
		{
			board[row][col]='Q';
			placedQueens++;
			
			ImageView queenView = new ImageView(queenImg);
			queenView.setFitWidth(50);
			queenView.setFitHeight(50);
			btn.setGraphic(queenView);
			
			if(placedQueens == board.length)
			{
				mediaView.setVisible(true);
				 mediaPlayer.play();
				 
				 mediaPlayer.setOnEndOfMedia(()->{
					 mediaView.setVisible(false);
					 mediaPlayer.stop();
					 
					 Platform.runLater(()->{
						 showAlertWithOption("Winner","You plaed all queens safely!",primaryStage,board,buttons,grid);
					     placedQueens = 0;      //**************
					     return;
					 });
				 });
			}
		}
		else
		{
			showAlert("Invalid Move","A queen already attacks this Square!");
		}
	}
    
	private boolean isSafe(int row,int col,int l,char board[][])
	{
		//row & col check
		for(int i=0 ; i<l ; i++)
		{
			if(board[row][i] == 'Q') return false;
			
			if(board[i][col]  == 'Q') return false;
		}
		
		// down to right
		for(int r=row+1,c=col+1 ; r<l && c<l ; r++, c++)
		{
			if(board[r][c] == 'Q') return false;
		}
		// up to left
		for(int r=row-1,c=col-1 ; r>=0 && c>=0 ; r--,c--)
		{
			if(board[r][c]=='Q') return false;
		}
		// down to left
		for(int r=row+1,c=col-1 ; r<l && c>=0 ; r++,c--)
		{
			if(board[r][c]=='Q') return false;
		}
		// up to right
		for(int r=row-1,c=col+1 ; r>=0 && c<l ; r--,c++)
		{
			if(board[r][c] == 'Q') return false;
		}
		
		return true;
	}
	
	private void showAlertWithOption(String title,String header,Stage primaryStage,char board[][],Button buttons[][],GridPane grid)
	{
		String msg = "Do u want Play Again or Exit?";
		
		Alert alert = new Alert(Alert.AlertType.NONE);
		alert.setTitle(title);
		alert.setHeaderText(header);
		alert.setContentText(msg);
		
		alert.getDialogPane().setPrefSize(400,200);
		alert.getDialogPane().setStyle("-fx-font-size : 13px");
		
		ButtonType playAgain = new ButtonType("Play Again");
		ButtonType exit = new ButtonType("Exit");
		
		alert.getButtonTypes().addAll(playAgain,exit);
		
		Optional<ButtonType> res = alert.showAndWait();
		
		if(res.isPresent() && res.get()== playAgain)
		{
			resetBoard(primaryStage,board,buttons,grid);
		}
		else
		{
			primaryStage.close();
		}
	}
	
	private void resetBoard(Stage primaryStage,char board[][],Button buttons[][],GridPane grid)
	{
		placedQueens= 0;
		for(int i=0 ; i<board.length ; i++)
		{
			for(int j=0 ; j<board.length ; j++)
			{
				board[i][j] = '.';
				buttons[i][j].setGraphic(null);
				
				int row = i,col=j;
				
				buttons[row][col].setOnAction(e1->{
	    			handleClick(primaryStage,row,col,buttons[row][col],board,buttons,grid);
	    		});
			}
		}
	}
	
	private void showAlert(String title, String msg)
	{
		Alert alert = new Alert(Alert.AlertType.INFORMATION);
		alert.setTitle(title);
		alert.setHeaderText(null);
		alert.setContentText(msg);
		
		alert.showAndWait();
	}
	public static void main(String args[])
	{
		Application.launch(args);
	}
}
