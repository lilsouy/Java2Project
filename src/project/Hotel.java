
package project;

import java.util.ArrayList;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import java.util.HashMap;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Hotel extends Service{
   private Scene scene;
     private String name;
    private static double pricePerNight = 800;
    private int numOfDays;
    private ArrayList<String> hotel;

    public Hotel(Scene scene, String name, int numOfDays, ArrayList<String> hotel, String serviceName, boolean isAvailable, ArrayList<String> service) {
        super(serviceName, isAvailable, service);
        this.scene = scene;
        this.name = name;
        this.numOfDays = numOfDays;
        this.hotel = hotel;
    }
    
    
    public ArrayList<String> getHotel() {
        return hotel;
    }
    
    @Override
    public String book(){
        try{
        Scanner input = new Scanner (System.in);
        
         System.out.println("Choose a hotel from the Previous list");
         String h1 = input.nextLine();
         
         if (getHotel().contains(h1)){
        
         System.out.print("Enter your name: ");
           name = input.next();
          
          System.out.print("How many days are you staying? ");
           numOfDays = input.nextInt();
           
           System.out.println("the price: "+calculateTotalPrice());
           
           return String.format("Booking confirmed");}
         else{
            return "Hotel not found!";
         }
        }catch (InputMismatchException e){
                     return("PLEAS ENTER A VALID CHOICE!!");
                     }
         
    }
  
    public double calculateTotalPrice() {
        return pricePerNight * numOfDays;
    }

     @Override
    public String toString() {
        return "Booking a Hotel room to: " + name + " for: "+numOfDays+" days \nEnjoy your time with us. THANK YOU";
    }
    
    
    public Hotel(){
        VBox layout = new VBox(20);
        layout.setAlignment(Pos.CENTER);
        layout.setStyle("-fx-background-color: #FFF0F5; -fx-font-size: 15px;");
       
        Label L1 = new Label("ِOur List of Hotels: ");
        
        hotel = new ArrayList<>();
        hotel.add("Hilton Riyadh Hotel & Residences");
        hotel.add("Crowne Plaza Riyadh RDC Hotel & Convention");
        hotel.add("The Ritz-Carlton, Riyadh");
        hotel.add("Four Seasons Hotel Riyadh");
        hotel.add("InterContinental Riyadh");
        hotel.add("voco Riyadh");
        hotel.add("Burj Rafal Hotel");
        hotel.add("Al Faisaliah Hotel");
        hotel.add("Crowne Plaza Riyadh Al Waha");
        hotel.add("Rosh Rayhaan by Rotana");
        
        HashMap<String, String> Details = new HashMap<>();
        Details.put("Hilton Riyadh Hotel & Residences", " King Fahd Rd, Riyadh\n 011-2345678");
        Details.put("Crowne Plaza Riyadh RDC Hotel & Convention", " Al Raed District, Riyadh\n 011-8765432");
        Details.put("The Ritz-Carlton, Riyadh", " Al Hada District, Riyadh\n 011-2822222");
        Details.put("Four Seasons Hotel Riyadh", " Kingdom Tower, Olaya, Riyadh\n 011-2115000");
        Details.put("InterContinental Riyadh", " King Saud Rd, Riyadh\n 011-4655000");
        Details.put("voco Riyadh", " King Fahd Branch Rd, Riyadh\n 011-4579999");
        Details.put("Burj Rafal Hotel", " King Fahd Rd, Riyadh\n 011-5117777");
        Details.put("Al Faisaliah Hotel", " Olaya Street, Riyadh\n 011-2732222");
        Details.put("Crowne Plaza Riyadh Al Waha", " King Abdullah Rd, Riyadh\n 011-4553344");
        Details.put("Rosh Rayhaan by Rotana", " Olaya Street, Riyadh\n 011-4479888");
       
        
        ListView<String> listView = new ListView<>();
        listView.getItems().addAll(hotel);
        
        listView.setOnMouseClicked(e -> {
            String selectedHotel = listView.getSelectionModel().getSelectedItem();
            if (selectedHotel != null) {
                HotelDetails(selectedHotel, Details.get(selectedHotel));
            }
        });
          
       Button backButton = new Button("Back");
        backButton.setOnAction(e -> {
            TheProject.getStage().setScene(new ServiceScreen().getScene());
        });
        
        TheProject.getStage().setTitle("Hotel Service"); 
        
        layout.getChildren().addAll(L1, listView,backButton);
        
        scene = new Scene(layout, 400, 300); 
    }

    public Scene getScene() {
        return scene;
    }  
    
    private void HotelDetails(String hotelName, String details) {
        Stage w2 = new Stage();
        w2.setTitle("Hotel Details");

        Label L1 = new Label( hotelName);
        Label L2 = new Label(details);

        VBox layout = new VBox(15);
        layout.setAlignment(Pos.CENTER);
        layout.getChildren().addAll(L1, L2);

        Scene scene = new Scene(layout, 300, 200);
        w2.setScene(scene);
        w2.show();
    }
    
    
}
