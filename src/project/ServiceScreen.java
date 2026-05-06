
package project;

import java.util.ArrayList;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class ServiceScreen {
    
    private Scene scene; 
    
    public ServiceScreen(){
         
         VBox layout = new VBox(20);
        layout.setAlignment(Pos.CENTER);
        layout.setStyle("-fx-background-color: #FFF0F5; -fx-font-size: 15px;");
      
        Label L1 = new Label("ِOur services: ");
       
        ArrayList<String> service = new ArrayList<>();
        service.add("Hospitals");
        service.add("Hotels");
        service.add("Restaurants");
        service.add("Transportation");
        service.add("Malls");
        
        ListView<String> listView = new ListView<>();
        listView.getItems().addAll(service);
        
        layout.getChildren().addAll(L1, listView);
        
        listView.setOnMouseClicked(e ->{
            String choice = listView.getSelectionModel().getSelectedItem();
            Stage stage = TheProject.getStage(); 
           
        
            switch (choice){
                case "Hospitals":
                stage.setScene(new Hospital().getScene());
                break;
            case "Hotels":
                stage.setScene(new Hotel().getScene());
                break;
            case "Restaurants":
                stage.setScene(new Restaurant().getScene());
                break;
            case "Transportation":
                stage.setScene(new Transportation().getScene());
                break;
            case "Malls":
                stage.setScene(new Mall().getScene());
                break;
            }
         
        });
         Button backButton = new Button("Back");
        
        layout.getChildren().add(backButton);

        backButton.setOnAction(e -> {
        MainMenuScreen ss = new MainMenuScreen();
            TheProject.setScene(ss.getScene());
        });
        scene = new Scene(layout, 400, 300); 
       
    }
    
      public Scene getScene() {
        return scene;
    }
    
}
