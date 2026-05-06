
package project;

import java.util.ArrayList;
import java.util.Scanner;

public abstract class Service implements Bookable {
    protected  String serviceName;
    protected  boolean isAvailable;
    private ArrayList<String> service;

    public Service(String serviceName, boolean isAvailable, ArrayList<String> service) {
        this.serviceName = serviceName;
        this.isAvailable = isAvailable;
        this.service = service;
    }

    public Service(){
       service = new ArrayList<>(); 
    }
    
    public void SerchService(){
         Scanner input = new Scanner(System.in);
        
         System.out.println("Enter the name of the service: ");
         String servicename = input.nextLine();
         
        service.add("Mall");     
        service.add("Transportation");
        service.add("Hotel");
        service.add("Hospital");
        service.add("Restaurant");
        
        
        if (!service.contains(servicename)){
            isAvailable = false;
            System.out.println("Sorry, we do not offer this service right now.");
        }
        else{
            System.out.println("choose from the list: ");
        }
    }

    public String getServiceName() {
        return serviceName;
    }

    public void setServiceName(String serviceName) {
        this.serviceName = serviceName;
    }

    public boolean isIsAvailable() {
        return isAvailable;
    }

    public void setIsAvailable(boolean isAvailable) {
        this.isAvailable = isAvailable;
    }
   
    
    public abstract String book(); 
    
}
