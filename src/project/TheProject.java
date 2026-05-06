
package project;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;
import javafx.application.Application;
import javafx.stage.Stage;

public class TheProject extends Application {
    
    private static Stage primaryStage;
    
    @Override
    public void start(Stage primaryStage) {
        LoginScreen login = new LoginScreen();
        login.start(primaryStage);
      
        TheProject.primaryStage = primaryStage;
        TheProject.setStage(primaryStage);
        primaryStage.show();
      }
    
    public static void setScene(javafx.scene.Scene scene) {
        primaryStage.setScene(scene);
    }
    
    public static void setStage(Stage stage) {
    primaryStage = stage;
    }
    
    public static Stage getStage() {
    return primaryStage;
    }
    
    public static void main(String[] args) {
        launch(args);
        Scanner input = new Scanner(System.in);
        
        List<Restaurant> restaurants  = new ArrayList<>();
        List<Mall> malls = new ArrayList<>(); 

 // Restaurant
  FastFood Fast1=new FastFood("Byat Al-Shawirma","Al Quds Rd",4.6,true,"Shawirma and more");
  Fast1.setRateing(4.5);
  restaurants.add(Fast1);
  
  FastFood Fast2=new FastFood("KFC","Riyadh",4.5,false,"chicken");
 restaurants.add(Fast2);

FastFood Fast3=new FastFood("McDonalds","Khurais Rd",4.6,false,"Burger");
restaurants.add(Fast3);

 FineDining Fine1=new FineDining("Oulu","Sulimaniyah",4.2,true,"Italian");
  Fine1.setRateing(4.8);
  restaurants.add(Fine1);
  
FineDining Fine2=new FineDining("Off-white","Al-Nafel",4.4,true,"Armenian");
restaurants.add(Fine2);

FineDining Fine3=new FineDining("Public","Al Safarat",4.7,true,"Italian");
Fine3.setRateing(4.8);
restaurants.add(Fine3);
        
        String[] shop = {"Zara", "Apple store", "H&M", "Nike", "Alo","Foot Locker","Dior"};

   Mall mall1=new Mall("Riyadh Park","Al Aqiq",shop,shop.length,false,Fast1);
    malls.add(mall1);
   
 Mall mall2=new Mall("Al nakheel mall","Al-mughrizat",shop,shop.length,true,Fast1);
    malls.add(mall2);
   
  Mall mall3=new Mall("Al Faisaliah mall","Olaya",shop,shop.length,false,Fast1);
    malls.add(mall3);  
    
  Mall mall4=new Mall("Granada mall","Ghirnatah",shop,shop.length,true,Fast1);
    malls.add(mall4);                                                                   
          
          
        Hotel hotel1 = new Hotel();
        Hospital hospital1 = new Hospital();
        Restaurant restaurant1 = new Restaurant();
        // يبحث عن خدمة 
        ObjService obj = new ObjService();
        obj.search();
        
        int Choice = 0;
        
              do{
                 try {
                     TextFileWrite file = new TextFileWrite();
                     TextFileRead fileR = new TextFileRead();
        System.out.println("1- Book a hotel room\n 2- Book a Hospital appointment\n 3- Book a Restaurant table\n 4- show malls\n 5- to Exit ");
         Choice = input.nextInt();
        switch(Choice){
            case 1:
                String hot = hotel1.book();
                System.out.println(hot);
                if ( !hot.equalsIgnoreCase("Hotel not found!")){
                 file.OpenFile();
              file.addRecords(hotel1);
              file.CloseFile();
                fileR.OpenFile(); 
              fileR.readRecords(); 
              fileR.CloseFile();}
                break;
            case 2:
                String hos = hospital1.book();
                System.out.println(hos);
                if ( !hos.equalsIgnoreCase("Hospital not found!")){
                file.OpenFile();
              file.addRecords(hospital1);
              file.CloseFile();
                fileR.OpenFile(); 
              fileR.readRecords(); 
              fileR.CloseFile();}
                break;
            case 3: 
                String res = restaurant1.book();
                System.out.println(res);
                if ( !res.equalsIgnoreCase("restaurant not found!")){
                file.OpenFile();
              file.addRecords(restaurant1);
              file.CloseFile();
              fileR.OpenFile(); 
              fileR.readRecords(); 
              fileR.CloseFile();}
                break;
            case 4: 
                System.out.println("Mall Details:");
      for (int i = 0; i <malls.size();i++) {
          System.out.println(" "+malls.get(i));
        System.out.println("List of shops in this mall:");
      malls.get(i).displayShops();
       }
      break;
       case 5:
       System.out.println("Thank you");
                break;
            default: 
                System.out.println("INVALID CHOICE!! CHOOSE ANOTHER ONE");
                break;
        }
                 } catch (InputMismatchException e){
                     System.out.println("PLEAS ENTER A VALID CHOICE!!");
                     input.nextLine();
                 } 
                 }while(Choice != 5);
              }
              }
