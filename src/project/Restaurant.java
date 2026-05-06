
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

public class Restaurant extends Service {
     private String RestName;
     private double rateing;
     private Scene scene;
     private boolean Booking;
     private ArrayList<String> restaurants;
     private String name;
     private int time;
 
// constructor

    public Restaurant(String RestName, double rateing, Scene scene, boolean Booking, ArrayList<String> restaurants, String name, int time, String serviceName, boolean isAvailable, ArrayList<String> service) {
        super(serviceName, isAvailable, service);
        this.RestName = RestName;
        this.rateing = rateing;
        this.scene = scene;
        this.Booking = Booking;
        this.restaurants = restaurants;
        this.name = name;
        this.time = time;
    }
   
   
// getters 

    public String getRestName() {
        return RestName; }

    public double getRateing() {
        return rateing;}

    public ArrayList<String> getRestaurants() {
        return restaurants;
    }

 // setters

    public void setRestName(String RestName) {
        this.RestName = RestName;
    }

    public void setRateing(double rateing) {
        this.rateing = rateing;
    }
    
    
    @Override
    public String book(){
        try{
        Scanner input = new Scanner (System.in);
        
        System.out.println("Choose a resaurant from the Previous list");
                 RestName = input.nextLine();
                
                if (getRestaurants().contains(RestName)){
        
        System.out.print("Enter your name: ");
           name = input.next();
           
            System.out.print("Time of your reservation? ");
           time = input.nextInt();
           
           return "Booking confirmed ";}
                else {
                    return "restaurant not found!";
                }
        }catch (InputMismatchException e){
                     return("PLEAS ENTER A VALID CHOICE!!");
                     }
    }
    
    @Override
public String toString(){
 return String.format("reservation for: %s Restaurant name: %s Rating:%f at time: %d",name,RestName,rateing,time);
}
  
    public Restaurant(){
        VBox layout = new VBox(20);
        layout.setAlignment(Pos.CENTER);
        layout.setStyle("-fx-background-color: #FFF0F5; -fx-font-size: 15px;");
        
        
        Label L1 = new Label("ِOur List of restaurants: ");
        
        restaurants = new ArrayList<>();
        restaurants.add("KFC");
        restaurants.add("McDonald's");
        restaurants.add("Byat Al-Shawirma");
        restaurants.add("Al Orjouan");
        restaurants.add("Myazu");
        restaurants.add("Takya");
        restaurants.add("Mama Noura");
        restaurants.add("Azzurro");
        restaurants.add("Chi Spacca");
        restaurants.add("San Carlo Cicchetti");
        
        HashMap<String, String> Details = new HashMap<>();
        Details.put("KFC", "4.5");
        Details.put("McDonald's", "4.8");
        Details.put("Byat Al-Shawirma", "4");
        Details.put("Al Orjouan", "3.9");
        Details.put("Myazu", "4.1");
        Details.put("Takya", "3");
        Details.put("Mama Noura", "4.6");
        Details.put("Azzurro", "4.9");
        Details.put("Chi Spacca", "4");
        Details.put("San Carlo Cicchetti", "4.2");
        
        
        
        ListView<String> listView = new ListView<>();
        listView.getItems().addAll(restaurants);
        
        listView.setOnMouseClicked(e -> {
            String selectedRestaurant = listView.getSelectionModel().getSelectedItem();
            if (selectedRestaurant != null) {
                Details(selectedRestaurant, Details.get(selectedRestaurant));
            }
        });
        
       Button backButton = new Button("Back");
        backButton.setOnAction(e -> {
            TheProject.getStage().setScene(new ServiceScreen().getScene());
        });
        
        TheProject.getStage().setTitle("Restaurant Service");
        
        layout.getChildren().addAll(L1, listView,backButton);
        
        scene = new Scene(layout, 400, 300);
        
    }
    
     public Scene getScene() {
        return scene;
    }
     
      private void Details(String trName, String details){
         Stage w3 = new Stage();
        w3.setTitle("Restaurant Details");
        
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
