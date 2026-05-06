
package project;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.InputMismatchException;
import java.util.Scanner;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Hospital extends Service{
    private Scene scene;
    private boolean emergencyAvailable;
    private String name;
    private ArrayList<String> hos;
    private int time;

    public Hospital(Scene scene, boolean emergencyAvailable, String name, ArrayList<String> hos, int time, String serviceName, boolean isAvailable, ArrayList<String> service) {
        super(serviceName, isAvailable, service);
        this.scene = scene;
        this.emergencyAvailable = emergencyAvailable;
        this.name = name;
        this.hos = hos;
        this.time = time;
    }

  

    public boolean isEmergencyAvailable() {
        return emergencyAvailable;
    }
    
    @Override
      public String book(){
          try{
        Scanner input = new Scanner (System.in);
        
        System.out.println("Choose a hospital from the Previous list");
                String h2 = input.nextLine();
                
                if (getHos().contains(h2)){
        
         System.out.print("Enter your name: ");
           name = input.next();
          
          System.out.print("Is it an emergency ");
           emergencyAvailable = input.nextBoolean();
           
                    System.out.println("what time are you avalible? ");
                    time = input.nextInt();
           
           return String.format("Booking confirmed"); }
                else {
                    return "Hospital not found!";
                }
          }catch (InputMismatchException e){
                     return("PLEAS ENTER A VALID CHOICE!!");
                     }
    }
      
  @Override
  public String toString(){
      return String.format("Hospital Appointment for: "+name+"at: "+time);
  }
 
    public Hospital(){
        VBox layout = new VBox(20);
        layout.setAlignment(Pos.CENTER);
        layout.setStyle("-fx-background-color: #FFF0F5; -fx-font-size: 15px;");
                
        Label L1 = new Label("ِOur List of Hospitals: ");
        
        hos = new ArrayList<>();
        hos.add("King Saud Medical City");
        hos.add("King Abdulaziz Medical City");
        hos.add("Dr. Sulaiman Al Habib Hospital");
        hos.add("Prince Sultan Military Medical City");
        hos.add("Dallah Hospital");
        hos.add("King Khalid University Hospital");
        hos.add("Al Jazeera Hospital");
        hos.add("Riyadh National Hospital");
        hos.add("Dr. Abanamy Hospital");
        hos.add("Specialized Medical Center Hospital");
        
        HashMap<String, String> Details = new HashMap<>();
        Details.put("King Saud Medical City", "Book via Sehhaty App");
        Details.put("King Abdulaziz Medical City", "Book via website or phone");
        Details.put("Dr. Sulaiman Al Habib Hospital", "Book via HMG App or Website");
        Details.put("Prince Sultan Military Medical City", "Book via Military Health Services App");
        Details.put("Dallah Hospital", "Book via Dallah App or Website");
        Details.put("King Khalid University Hospital", "Book via Sehhaty App or in person");
        Details.put("Al Jazeera Hospital", "Book via phone");
        Details.put("Riyadh National Hospital", "Book via phone");
        Details.put("Dr. Abanamy Hospital", "Book via phone");
        Details.put("Specialized Medical Center Hospital", "Book via SMC Website or App");
       
        ListView<String> listView = new ListView<>();
        listView.getItems().addAll(hos);
        
        listView.setOnMouseClicked(e -> {
            String selectedHospital = listView.getSelectionModel().getSelectedItem();
            if (selectedHospital != null) {
                HospitalDetails(selectedHospital, Details.get(selectedHospital));
            }
        });
        
       Button backButton = new Button("Back");
        backButton.setOnAction(e -> {
            TheProject.getStage().setScene(new ServiceScreen().getScene());
        });
        
        TheProject.getStage().setTitle("Hospital Service");
        
        layout.getChildren().addAll(L1, listView,backButton);
        
        scene = new Scene(layout, 400, 300);
    }
    
    public Scene getScene() {
        return scene;
    }
    
    private void HospitalDetails(String HosName, String details){
        Stage w1 = new Stage();
        w1.setTitle("Hospital Details");
        
        Label L1 = new Label(HosName);
        Label L2 = new Label(details);
        
        VBox layout = new VBox(15);
        layout.setAlignment(Pos.CENTER);
        layout.getChildren().addAll(L1, L2);
        
        Scene scene = new Scene(layout, 300, 200);
        w1.setScene(scene);
        w1.show();  
    }

    public ArrayList<String> getHos() {
        return hos;
    }
   
}
