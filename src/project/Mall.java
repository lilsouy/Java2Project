
package project;

import java.util.List;
import java.util.ArrayList;
import java.util.Scanner;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.layout.VBox;

public class Mall extends Service {
   private String name;  
private String Location;
private String[] shop;
private int numOfShops;
private Restaurant restaurant;
private boolean needSerivce;
private Scene scene;


// constructor



  public Mall(String name, String Location,
 String[] shop,int numOfShops,boolean needSerivce, Restaurant restaurant) {
      super();
       this.name = name;
       this.Location = Location;
       this.shop=shop;
       this.numOfShops = shop.length;
      this.needSerivce=needSerivce;
       this.restaurant = restaurant;
    }
  //new
   public void displayShops() {
        System.out.println("Shops in this mall:");
     for (String shops : shop) {
            System.out.println(shops);
        }
    }     
// setters

    public void setName(String name) {
        this.name = name;
    }

    public void setLocation(String Location) {
        this.Location = Location;
    }

    public void setNumOfShops(int numOfShops) {
        this.numOfShops = numOfShops;
    }

 

    public void setRestaurant(Restaurant restaurant) {
        this.restaurant = restaurant;
    }
  
    
// getters

    public String getName() {
        return name;
    }

    public String getLocation() {
        return Location;
    }

    public int getNumOfShops() {
        return numOfShops;
    }



    public Restaurant getRestaurant() {
        return restaurant;
    }
 
// Other methods 

public void checkRest(String restaurantName){
 if ( restaurant!=null &&restaurant.getRestName().equalsIgnoreCase(restaurantName)){
 System.out.println("The restaurant "+restaurantName+" is available in this mall.");}  

 else { System.out.println("The restaurant "+restaurantName+" is not available in this mall.");} 
}  
   
@Override
public String book(){
 Scanner input=new Scanner(System.in);
if(needSerivce==true){
System.out.println("what is name of restaurante you want a reservation at?");
String choise=input.next();
System.out.println("you have a reservation at "+choise);}

return "Thank you " ;
}  

@Override
public String toString(){
 return String.format("Mall name: %s  Location : %s  number of shops:%d ",name,Location,numOfShops);
}  

   
    public Mall(){
         VBox layout = new VBox(20);
         layout.setAlignment(Pos.CENTER);
        layout.setStyle("-fx-background-color: #FFF0F5; -fx-font-size: 15px;");
        
        
        Label L1 = new Label("ِOur List of Malls: ");
        
        ArrayList<String> malls = new ArrayList<>();
        malls.add("Riyadh Park Mall");
        malls.add("Al Nakheel Mall");
        malls.add("Riyadh Gallery Mall");
        malls.add("Granada Center");
        malls.add("Panorama Mall");
        malls.add("Hayat Mall");
        malls.add("Sahara Mall");
        malls.add("Al Faisaliah Mall");
        malls.add("Riyadh Avenue Mall");
        malls.add("Al Hamra Mall");
       
        
        ListView<String> listView = new ListView<>();
        listView.getItems().addAll(malls);
        
        Button backButton = new Button("Back");
        backButton.setOnAction(e -> {
            TheProject.getStage().setScene(new ServiceScreen().getScene());
        });
        
        TheProject.getStage().setTitle("Mall Service");
        
        layout.getChildren().addAll(L1, listView,backButton);
        
        scene = new Scene(layout, 400, 300);
       
        
    }
    public Scene getScene() {
        return scene;
    }
    

}
