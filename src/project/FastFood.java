
package project;

import java.util.ArrayList;
import javafx.scene.Scene;

public class FastFood extends Restaurant{
    private String menu; 
// constcutor

    public FastFood(String menu, String RestName, double rateing, boolean Booking, String name) {
       // super(RestName, rateing, scene, Booking, restaurants, name, time, serviceName, isAvailable, service);
        this.menu = menu;
    }

   

   
  
 // getters
  public String getMenu() {        
      return menu; }
 //setters
  public void setMenu(String menu) {        
      this.menu = menu; }
 // other methods
 @Override
  public String toString(){ 
      return String.format("Restaurant name: %s   Rate:%1f  resteurant menu: %s",super.getRestName(),super.getRateing(), menu);
  }
  
  
    
}
