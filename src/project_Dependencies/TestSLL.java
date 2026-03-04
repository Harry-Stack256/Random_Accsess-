/**
 * Test a SinglyLinkedList class and its methods.
 *
 * @author (COSC 311, W '26)
 * @version (1-26-26)
 */

package project_Dependencies;

import java.util.*;
public class TestSLL {
	public static void main (String [] rags)
	{
		// create a singly linked list of strings
		SinglyLinkedList<String> list = new SinglyLinkedList<> ();
		
		// add a few strings to the list and output the list
		list.add("Tom");
		list.add("Kimmy");
		list.add("Ed");
		System.out.println(list);
		list.add(1,"own");
		list.add("jason");
		list.add("Andy");
		System.out.println(list);
		
		// delete node at index 2
		list.remove(2);
		System.out.println(list);
		
		// is 'tom' in the list?
		if (list.indexOf("tom")!= -1)
			System.out.println("tom is in the list");
		else
			System.out.println("tom is not in the list");
		
		
		// create a list of Pairs
		SinglyLinkedList<Pair<Integer>> pairList = new SinglyLinkedList<> ();
	
		// add two pairs to the list
		pairList.add(new Pair<Integer>(2,5));
		pairList.add(new Pair<Integer>(10,100));
		
		// get the first pair and display it
		Pair<Integer> firstPair = pairList.get(0);
		System.out.println(firstPair);
		
		// display all the pairs
		System.out.println(pairList);
		
		// create a singly linked list of integers, and then printout the sum of nodes
		SinglyLinkedList <Integer> intList = new SinglyLinkedList<>();
		intList.add(10); intList.add(20); intList.add(0,30);
		System.out.println  (intList);
		
		// output sum of numbers in the list - O(n^2)
		int sum = 0;
		for (int i=0; i < intList.size(); i++)
			sum = sum + intList.get(i);
		System.out.println (sum);
		
		// use an iterator to traverse the list- O(n)
		Iterator <Integer> myItr = intList.iterator();
		sum =0;
		while (myItr.hasNext()) 
			sum += myItr.next();
		System.out.println (sum);
			
	}
}


