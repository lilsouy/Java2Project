
package project;

import java.util.ArrayList;
import javafx.scene.Scene;

public class FineDining extends Restaurant{
    private String cuisine;
// constcutor

    public FineDining(String cuisine, String RestName, double rateing, boolean Booking, String name) {
       // super(RestName, rateing, scene, Booking, restaurants, name, time, serviceName, isAvailable, service);
        this.cuisine = cuisine;
    }

   

    

// getters  
  public String getCuisine() {
        return cuisine;    
  }
// setters 
        public void setCuisine(String cuisine) {
        this.cuisine = cuisine;
        }
// other methods@Override
public String toString(){    
return String.format("Restaurant name: %s   :  Rate:%1f  restaurent cuisine: %s  ",super.getRestName(),super.getRateing() ,cuisine);
}
}



