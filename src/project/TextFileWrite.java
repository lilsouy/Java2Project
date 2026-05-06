
package project;

import java.io.FileNotFoundException;
import java.util.Formatter;
import java.util.FormatterClosedException;

public class TextFileWrite {
    private Formatter o;
   public void OpenFile(){
    try{
    o = new Formatter("booking.txt");
} catch (SecurityException  e ){
    System.err.println("You do not have write access to this file.");
    System.exit(1);
} catch (FileNotFoundException e ){
    System.err.println("Error opening or creating file.");
    System.exit(1);
}
}
   public void addRecords(Bookable b){
        try{
            o.format(b.toString());
            o.format("\n");
        } catch (FormatterClosedException e ){
            System.err.println("Error writing to file");
        }
    }
   public void CloseFile(){
      if ( o != null ) 
          o.close();
       
   }
}
