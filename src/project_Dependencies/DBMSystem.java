/**
 * Description: Writing to and reading from a random access file 
 *
 * @author (COSC 311, W'26)
 * @version (1-21-26)
 */

package project_Dependencies;

import java.io.*;
import java.util.*;

public class DBMSystem {
	private static Scanner keyboard;
    private static Scanner fin;
    private static RandomAccessFile raf;
    private static File file;
    private static final int RECSIZE = 92;

    public static void main(String[] args){
		keyboard = new Scanner (System.in);
		
		try {
			// get the input text file name
			System.out.print("Enter an input file name: ");
	        String inputFile = keyboard.next();
	        file = new File (inputFile);
	        fin = new Scanner(file);
	        
	        // get the output (random access file) name
	        System.out.print("Enter an output file name: ");
	        String outputFile = keyboard.next();
	        file = new File (outputFile);
	        
	        // build a random access file 
	        raf = new RandomAccessFile(file,"rw");
	        build ();
	        
	        // display the ninth student's record
	        Student student = new Student();
	        raf.seek(8*RECSIZE);
	        student.readFromFile(raf);
	        System.out.println ("\n9th student is:\n" + student);
	        
	        // change the 9th student GPA to 4
	        student.setGPA(4.0);
	        
	        // write the updated 9th student record back to the random access file
	        raf.seek(8*RECSIZE);
	        student.writeToFile(raf);
	        
	        // display the contents of the random access file 
	        display();
		}
		
		catch (InputMismatchException ex) 
        {System.out.println(ex.getMessage());keyboard.nextLine();}
        
		catch (FileNotFoundException ex) {
        	System.out.println(ex.getMessage());
        }
        
        catch (IOException ex) {
        	System.out.println(ex.getMessage());
        }
		
    }
    
    /**
	 *  build the random access file. It reads from the text file
	 *  and writes student's record to the random access file 
	 *  
	 *  @param  none
	 *  @return none
	 */
    public static void build ()throws IOException {
    	Student student = new Student();
    	while (fin.hasNext()) {
    		student.readFromTextFile(fin);
    		//System.out.println(student);
    		student.writeToFile(raf);	
    	}
    }
    
    
    /**
	 *  display the random access file. It reads the student's record one-by-one
	 *  from the random access file, and writes them to the screen
	 *  
	 * @param none
	 * @return none
	 */
    public static void display () {
    	Student student = new Student();
    	System.out.println("\n\nContents of the random access file");
    	try {
    		raf.seek(0);
	    	while (true) {
	    		student.readFromFile(raf);
	    		if (!student.getFirst().trim().equals("DELETED"))
	    			System.out.println(student);	
	    	}
    	}
    	catch (IOException ex) {}
    }
}
