
package project;


import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.text.Text;
import javafx.scene.layout.VBox;
import javafx.geometry.Pos;
public class MainMenuScreen {
     private Scene scene;

    public MainMenuScreen() {
        Text title = new Text("مرحباً! اختر نوع المستخدم:");
        
        Button ownerButton = new Button("I'm an Owner");
        Button userButton = new Button("I'm a User");
        Button showActivitiesButton = new Button("عرض قائمة الفعاليات");
         Button ServiceScreen = new Button("عرض قائمة الخدمات");        
         Button BookService = new Button("للحجز");

        ownerButton.setOnAction(e -> {
            OwnerAddActivityScreen ownerScreen = new OwnerAddActivityScreen();
            TheProject.setScene(ownerScreen.getScene());
        });

        userButton.setOnAction(e -> {
            UserSearchScreen userScreen = new UserSearchScreen();
            TheProject.setScene(userScreen.getScene());
        });
        showActivitiesButton.setOnAction(e -> {
          ActivityListScreen listScreen = new ActivityListScreen();
          TheProject.setScene(listScreen.getScene());
          });
        
         ServiceScreen.setOnAction(e -> {
           ServiceScreen ss = new ServiceScreen();             
           TheProject.setScene(ss.getScene());
            TheProject.getStage().setTitle("Our services");        
         });
         
                BookService.setOnAction(e -> {
            TheProject.getStage().close();         
                });
                
        VBox layout = new VBox(20, title, ownerButton, userButton, showActivitiesButton,ServiceScreen, BookService);
        layout.setAlignment(Pos.CENTER);
        layout.setStyle("-fx-padding: 30; -fx-background-color: #FFF0F5;");
        

        scene = new Scene(layout, 400, 300);
    }

    public Scene getScene() {
        return scene;
    }
}
