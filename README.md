# My java project "MAZAR"
### Project overview
Mazar is a Java-based tourism system that helps users explore and book services such as hotels, 
restaurants, malls, hospitals, and transportation options. 
The system includes two types of users: normal users and service owners. 
It also features a user-friendly GUI built with JavaFX and demonstrates all required object
oriented programming (OOP) concepts, including interface, inheritance, abstract class, 
polymorphism, exception handling, and file handling. 

## The classes
- Service class:
   - Abstract class
   - three private variables ( serviceName: String - isAvailable: Boolean - service:ArrayList<String>)
   - full constructor + Empty constructor
   - book() method to force some classes to implement it
   - SerchService() method checks if service exists
   - ArrayList<> with the services we offer
   - Full setter and getter
-  Transportation (JavaFX class):
   - JavaFX class display transportation service
   - One private variable ( scene:Scene )
   - getScene() method returns javaFX scene
   - Transportation() is GUI layout for transportation service screen
   - Details(trName: String, details: String) to show the details of a selected transportation type in a new window
 


## The Main class
- A static variable primaryStage is declared to manage the application’s main stage.
- An object login from LoginScreen class is created to display login interface using start method.
- After displaying the login screen, a Scanner object created to handle user input.
- Two ArrayList collections are initialized: one for Restaurant objects and another for Mall 
objects
- The restaurant and mall lists are filled with predefined data, including shop names and 
restaurant details.
- Objects from the Hotel, Hospital, and Restaurant classes are created to allow user interaction 
with different services.
- An object from the ObjService class is created to access specific methods that require a 
separate service layer. 
- The search method is called from the ObjService object to allow the user to search for 
available services. 
- A menu is displayed to the user using a switch statement inside a try-catch block. 
- If the user chooses to book a hotel room, the program asks for the hotel name and number of 
stay days, checks availability, and confirms or denies the booking. 
- If the user chooses to book a hospital appointment, the program requests the hospital name, 
appointment time, and urgency, then verifies and confirms the booking. 
- If the user chooses to book a restaurant table, the program requests the restaurant name and 
reservation time, then checks availability. 
- If the user chooses to view mall details, the program displays a list of malls along with their 
available shops. 
- If the user selects the exit option, the program ends properly. 
- If the user enters an invalid choice, a custom invalid choice message is displayed. 
- If the user enters a non-integer input, the catch block handles the exception and prompts the 
user to enter a valid number. 
- All actions occur inside a do-while loop, allowing continuous interaction until the user decides 
to exit. 
  
