package DSA_UI;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.image.*;

public class HomePage extends Application{
	public void start(Stage primaryStage)
	{
		Label welcome = new Label("Welcome to DSA Games Hub!!");
		welcome.setPadding(new Insets(50,0,0,390));
		welcome.getStyleClass().add("welcome");
		
		ImageView tictacView = getIcon("/Icons/tic-tac-toe.png");
		Button ticTacToeBt = new Button("Play Tic-Tac-Toe Game");
	    ticTacToeBt.getStyleClass().add("TicTacToeBt");
	    
	    ImageView queenView = getIcon("/Icons/queen.png");
	    Button queenBt = new Button("Play N Queen Game");
	    queenBt.getStyleClass().add("queenBt");
	    
	    ImageView sudokuView = getIcon("/Icons/queen.png");
	    Button sudokuBt = new Button("Play Soduku Game");
	    sudokuBt.getStyleClass().add("queenBt");
	    
	    HBox tttBox = new HBox(30,tictacView,ticTacToeBt);
	    tttBox.setStyle("-fx-padding: 0; -fx-alignment: center;");    //******* it helps to place the image and button correctly. the btn is placed center of the image.
	    HBox queenBox = new HBox(30,queenView,queenBt);
	    queenBox.setStyle("-fx-padding: 0; -fx-alignment: center;");
	    HBox sudokuBox = new HBox(30,sudokuView,sudokuBt);
	    sudokuBox.setStyle("-fx-padding: 0; -fx-alignment: center;");
	    
	    HBox games = new HBox(100,tttBox,queenBox,sudokuBox);
	    games.setAlignment(Pos.CENTER);
	    
	    Button exitBt = new Button("Exit");
	    exitBt.getStyleClass().add("exitBt");
	    exitBt.setAlignment(Pos.CENTER_LEFT);
	    
	    exitBt.setOnAction(e->{
	    	primaryStage.close();
	    });
	    
	    ticTacToeBt.setOnAction(e->{
	    	TicTacToeFX game1 = new TicTacToeFX();
	    	Stage gameStage1 = new Stage();
	    	try
	    	{
	    		game1.start(gameStage1);
	    	}
	    	catch(Exception ex)
	    	{
	    		ex.printStackTrace();
	    	}
	    });
	    
	    queenBt.setOnAction(e->{
	    	NQueens game2 = new NQueens();
	    	Stage gameStage2 = new Stage();
	    	try
	    	{
	    		game2.start(gameStage2);
	    	}
	    	catch(Exception ex)
	    	{
	    		ex.printStackTrace();
	    	}
	    });
	    
	    sudokuBt.setOnAction(e->{
	    	SudokuPuzzle game3 = new SudokuPuzzle();
	    	Stage gameStage3 = new Stage();
	    	try
	    	{
	    		game3.start(gameStage3);
	    	}
	    	catch(Exception ex)
	    	{
	    		ex.printStackTrace();
	    	}
	    });
	    
		VBox box = new VBox(100,welcome,games,exitBt);
		box.getStyleClass().add("scene");
	
		
		Scene scene = new Scene(box,1270,650);
		String cssPath = getClass().getResource("/styles/styles.css").toExternalForm();
		scene.getStylesheets().add(cssPath);
		
		
		primaryStage.setScene(scene);
		primaryStage.show();
	} 
	
	private ImageView getIcon(String path)
	{
		Image iconImage = new Image(getClass().getResourceAsStream(path));
		ImageView iconView = new ImageView(iconImage);
		iconView.setFitHeight(80);
		iconView.setFitWidth(80);
		return iconView;
	}
	
	public static void main(String[] args) 
	{
		Application.launch(args);
	}
}
