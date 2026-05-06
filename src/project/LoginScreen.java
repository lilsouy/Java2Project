
package project;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;

public class LoginScreen extends Application{
    
    @Override
    public void start(Stage stage){
      GridPane grid = new GridPane();
        
       // first stage 
      Label m = new Label("MAZAR");
      m.setStyle("-fx-font-size: 20px; -fx-text-fill: black; -fx-font-weight: bold;");
      grid.add(m,1,0);
      
      grid.setAlignment(Pos.CENTER);
      grid.setHgap(10);
      grid.setVgap(10);
      grid.setPadding(new Insets(30,30,30,30));
      grid.setStyle("-fx-background-color: #FFF0F5;");
      
      Label userName = new Label("User Name: ");
      grid.add(userName,0,1);
      
      TextField userField = new TextField();
      grid.add(userField,1,1);
      
      userField.setPromptText("USERNAME");
      
      Label pw = new Label("Password: ");
      grid.add(pw,0,2);
      
      PasswordField pwBox = new PasswordField();
      grid.add(pwBox,1,2);
      
      pwBox.setPromptText("PASSWORD");
      
      Button btn = new Button("Login");
      HBox hbBtn = new HBox(10);
      hbBtn.setAlignment(Pos.BOTTOM_RIGHT);
      hbBtn.getChildren().add(btn);
      grid.add(hbBtn, 1, 4);
      
      Scene scene1 = new Scene(grid, 400, 300);
      stage.setTitle("TOURISM SYSTEM");
      
        btn.setOnAction(e -> {
           MainMenuScreen menu = new MainMenuScreen();
    stage.setScene(menu.getScene());
        });
        
        stage.setScene(scene1);
        stage.setTitle("TOURISM SYSTEM");
        stage.show();
    }
}
