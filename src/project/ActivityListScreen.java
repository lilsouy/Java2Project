
package project;

import java.util.ArrayList;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.geometry.Pos;

public class ActivityListScreen {
    private Scene scene;

    public ActivityListScreen() {
        Label title = new Label("قائمة الفعاليات");

        
        ListView<String> activityListView = new ListView<>();
        activityListView.setPrefHeight(300);

       
      ArrayList<Activity> activities = ActivityDatabase.getAllActivities();       
      if (activities.isEmpty()) {
            activityListView.getItems().add("لا توجد فعاليات مسجلة حالياً.");
        } else {
            for (Activity activity : activities) {
                activityListView.getItems().add(activity.toString()); 
            }
        }

        Button backButton = new Button("رجوع");
        backButton.setOnAction(e -> {
            MainMenuScreen mainMenu = new MainMenuScreen();
            TheProject.setScene(mainMenu.getScene());
        });

        VBox layout = new VBox(10, title, activityListView, backButton);
        layout.setAlignment(Pos.CENTER);
        layout.setStyle("-fx-padding: 20; -fx-background-color: #FFF0F5;");
        scene = new Scene(layout, 500, 400);
    }

    public Scene getScene() {
        return scene;
    }
}
