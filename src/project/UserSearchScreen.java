
package project;

import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.scene.layout.HBox;
import javafx.geometry.Pos;
import java.util.List;
import java.util.stream.Collectors;

public class UserSearchScreen {
    
    private Scene scene;

    public UserSearchScreen() {
        Label title = new Label("ابحث عن فعالية");

        TextField categoryField = new TextField();
        categoryField.setPromptText("نوع الفعالية");

        TextField locationField = new TextField();
        locationField.setPromptText("الموقع");

        TextField timeField = new TextField();
        timeField.setPromptText("الوقت");

        TextField monthField = new TextField();
        monthField.setPromptText("الشهر (رقماً)");

        ComboBox<String> ageGroupBox = new ComboBox<>();
        ageGroupBox.getItems().addAll("أطفال", "كبار", "الكل");
        ageGroupBox.setPromptText("الفئة العمرية");

        Button searchButton = new Button("بحث");
        TextArea resultText = new TextArea();
        resultText.setEditable(false);
        resultText.setWrapText(true);

        Button backButton = new Button("رجوع");
        backButton.setOnAction(e -> {
            MainMenuScreen mainMenu = new MainMenuScreen();
            TheProject.setScene(mainMenu.getScene());
        });

        searchButton.setOnAction(e -> {
            String category = categoryField.getText().trim().toLowerCase();
            String location = locationField.getText().trim().toLowerCase();
            String time = timeField.getText().trim().toLowerCase();
            String monthText = monthField.getText().trim();
            String ageGroup = ageGroupBox.getValue();

            List<Activity> allActivities = ActivityDatabase.getAllActivities();

            List<Activity> matchedActivities = allActivities.stream()
                .filter(a -> (category.isEmpty() || a.getCategory().toLowerCase().contains(category)))
                .filter(a -> (location.isEmpty() || a.getLocation().toLowerCase().contains(location)))
                .filter(a -> (time.isEmpty() || a.getTime().toLowerCase().contains(time)))
                .filter(a -> {
                    if (monthText.isEmpty()) return true;
                    try {
                        int month = Integer.parseInt(monthText);
                        return a.getDateInMonth() == month;
                    } catch (NumberFormatException ex) {
                        return false; 
                    }
                })
                .filter(a -> (ageGroup == null || ageGroup.equals("الكل") || a.getAgeGroup().equalsIgnoreCase(ageGroup)))
                .collect(Collectors.toList());

            if (matchedActivities.isEmpty()) {
                resultText.setText("لم يتم العثور على نتائج. تأكد من تعبئة الحقول بشكل صحيح.");
            } else {
                StringBuilder sb = new StringBuilder();
                for (Activity act : matchedActivities) {
                    sb.append(act.toString()).append("\n------------------\n");
                }
                resultText.setText(sb.toString());
            }
        });

        HBox backButtonBox = new HBox(backButton);
        backButtonBox.setAlignment(Pos.CENTER_LEFT);

        VBox layout = new VBox(10,
            title,
            categoryField,
            locationField,
            timeField,
            monthField,
            ageGroupBox,
            searchButton,
            resultText,
            backButtonBox
        );

        
        layout.setAlignment(Pos.CENTER);
        layout.setStyle("-fx-padding: 20;");
        scene = new Scene(layout, 500, 550);
        layout.setStyle("-fx-background-color: #FFF0F5;");
    }

    public Scene getScene() {
        return scene;
    }
}
