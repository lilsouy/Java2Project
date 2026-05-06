
package project;

import java.io.File;
import java.io.FileNotFoundException; 
import java.util.NoSuchElementException; 
import java.util.Scanner;

public class TextFileRead {
  private Scanner input;  
  public void OpenFile(){
      try{
          input = new Scanner( new File("booking.txt"));
      } catch ( FileNotFoundException e ){
          System.err.println("Error opening or creating file.");
          System.exit(1);
      }
  }
  public void readRecords(){
      try{
          while( input.hasNext()){
              System.out.println(input.nextLine());
              System.out.println("One booking has been read");
          }
      }catch ( IllegalStateException e ){
          System.err.println( "Error reading from file." );
          System.exit( 1 );
      }
  }
  public void CloseFile(){
      if ( input != null )
          input.close();
  }
}
