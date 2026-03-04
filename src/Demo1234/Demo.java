/**
 * 
 */
package Demo1234;
import java.util.InputMismatchException;
import java.util.Iterator;
import java.util.Scanner;

import project_Dependencies.SinglyLinkedList;

/**
 * 
 */
public class Demo {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		///Write a static method that takes a singly linked list of type Integer as an argument, and
		///returns the sum of the values in the last two nodes. The method will return -1 if the list has
		///less than two nodes (see the Single-Linked List class given in the textbook or in demo 1-28-
		//26).
		
	
		
	}
	public static Integer  lasttwoNodes (SinglyLinkedList<Integer>list) {
		
		if(2>list.size()){
			return -1;
			
		}
		Iterator<Integer>myITR = list.iterator();
		
		//we need a counter to keep track of the elments in the list and we need sum varaible to get the sum of the last two nodes 
		
	
		int prevData = myITR.next();
		int currentData = myITR.next();
		
		while(myITR.hasNext()) {
			
			prevData= currentData;
			
			currentData= myITR.next();
			
		}
		return prevData+currentData;
		
		
		
	
		
	}
	
}