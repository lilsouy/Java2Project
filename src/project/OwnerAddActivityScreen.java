
package project;

import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.scene.layout.HBox;
import javafx.geometry.Pos;

public class OwnerAddActivityScreen {
   private Scene scene;

    public OwnerAddActivityScreen() {
        Label title = new Label("إضافة فعالية جديدة");

        TextField nameField = new TextField();
        nameField.setPromptText("اسم الفعالية ");

        TextField categoryField = new TextField();
        categoryField.setPromptText("نوعها");

        TextField locationField = new TextField();
        locationField.setPromptText("موقعها(أي حي)");

        TextField timeField = new TextField();
        timeField.setPromptText("الوقت ");

        TextField monthField = new TextField();
        monthField.setPromptText("الشهر (رقما)");

        CheckBox isAvailableCheck = new CheckBox("متاح الان؟");
        CheckBox isRiyadhSeasonCheck = new CheckBox("تابع لموسم الرياض؟");

        ComboBox<String> ageGroupBox = new ComboBox<>();
        ageGroupBox.getItems().addAll("أطفال", "كبار", "الكل");
        ageGroupBox.setPromptText("الفئة العمرية");

        Button saveButton = new Button("حفظ");

        Button backButton = new Button("رجوع");
        backButton.setOnAction(e -> {
            MainMenuScreen mainMenu = new MainMenuScreen();
            TheProject.setScene(mainMenu.getScene());
        });

        HBox backButtonBox = new HBox(backButton);
        backButtonBox.setAlignment(Pos.CENTER_LEFT);

        saveButton.setOnAction(e -> {
            try {
                String name = nameField.getText();
                String category = categoryField.getText();
                String location = locationField.getText();
                String time = timeField.getText();
                String monthText = monthField.getText();
                String ageGroup = ageGroupBox.getValue();

                if (name.isEmpty() || category.isEmpty()||  location.isEmpty() || time.isEmpty() || monthText.isEmpty() || ageGroup == null) {
                    throw new IllegalArgumentException("جميع الحقول يجب أن تكون مكتملة.");
                }
                int month;
                try {
                    month = Integer.parseInt(monthText);
                    if (month < 1 || month > 12) {
                        throw new IllegalArgumentException("الشهر يجب أن يكون بين 1 و 12.");
                    }
                } catch (NumberFormatException ex) {
                    throw new IllegalArgumentException("الشهر يجب أن يكون رقماً.");
                }

                Activity newActivity = new Activity();
                newActivity.setName(name);
                newActivity.setCategory(category);
                newActivity.setLocation(location);
                newActivity.setTime(time);
                newActivity.setMonth(month);
                newActivity.setAgeGroup(ageGroup);
                newActivity.setAvailable(isAvailableCheck.isSelected());
                newActivity.setRiyadhSeason(isRiyadhSeasonCheck.isSelected());

                ActivityDatabase.addActivity(newActivity);

                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setTitle("نجاح");
                alert.setHeaderText(null);
                alert.setContentText("تم إضافة النشاط بنجاح!");
                alert.showAndWait();

            } catch (IllegalArgumentException ex) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("خطأ");
                alert.setHeaderText(null);
                alert.setContentText(ex.getMessage());
                alert.showAndWait();
            }
        });

        VBox layout = new VBox(10,
            title,
            nameField,
            categoryField,
            locationField,
            timeField,
            monthField,
            ageGroupBox,
            isAvailableCheck,
            isRiyadhSeasonCheck,
            saveButton,
            backButtonBox 
        );

        layout.setAlignment(Pos.CENTER);
        layout.setStyle("-fx-padding: 20; -fx-background-color: #FFF0F5;");
        scene = new Scene(layout, 450, 550);
    }

    public Scene getScene() {
        return scene;
    }  
    
}
