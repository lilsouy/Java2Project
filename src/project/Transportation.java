
package project;

import java.util.ArrayList;
import java.util.HashMap;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Transportation {

    private Scene scene;
    
    public Transportation(){
        VBox layout = new VBox(20);
        layout.setAlignment(Pos.CENTER);
        layout.setStyle("-fx-background-color: #FFF0F5; -fx-font-size: 15px;");
        
        
        Label L1 = new Label("ِOur Transportation types: ");
        
        ArrayList<String> type = new ArrayList<>();
        type.add("riyadh metro");
        type.add("riyadh bus");
        type.add("uber");
        type.add("careem");
        type.add("bolt");
        type.add("jeeny");
        type.add("wsslini");
        
        HashMap<String, String> Details = new HashMap<>();
        Details.put("riyadh metro","via DARB app");
        Details.put("riyadh bus","via DARB app");
        
        
        ListView<String> listView = new ListView<>();
        listView.getItems().addAll(type);
        
        listView.setOnMouseClicked(e -> {
            String selectedTransportation = listView.getSelectionModel().getSelectedItem();
            if (selectedTransportation != null) {
                Details(selectedTransportation, Details.get(selectedTransportation));
            }
        });
 

         Button backButton = new Button("Back");
        backButton.setOnAction(e -> {
            TheProject.getStage().setScene(new ServiceScreen().getScene());
        });
        
        TheProject.getStage().setTitle("Transportation Service");
        
        layout.getChildren().addAll(L1, listView,backButton);
        
        scene = new Scene(layout, 400, 300);
    }
    
     public Scene getScene() {
        return scene;
    }
     private void Details(String trName, String details){
         Stage w3 = new Stage();
        w3.setTitle("Transportation Details");
        
        Label L1 = new Label(trName);
        Label L2 = new Label(details);
        
        VBox layout = new VBox(15);
        layout.setAlignment(Pos.CENTER);
        layout.getChildren().addAll(L1, L2);
        
        Scene scene = new Scene(layout, 300, 200);
        w3.setScene(scene);
        w3.show();
         
     }
}
