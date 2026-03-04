/**
 * Test an ordered SinglyLinkedList class and its methods.
 *
 * @author (COSC 311, W '26)
 * @version (1-26-26)
 */

package project_Dependencies;

import java.util.*;
public class TestOSLL {
	public static void main (String [] rags)
	{
		// create a singly linked list of strings
		OrderedSinglyLinkedList<String> list = new OrderedSinglyLinkedList<> ();
		
		// add a few strings to the list and output the list
		list.add("Tom");
		list.add("Kimmy");
		list.add("Ed");
		System.out.println(list);
		list.add("Own");
		list.add("Jason");
		list.add("Andy");
		System.out.println(list);
		
		// traverse the list and printout the list elements- not very efficient O(n^2)
		// can't do it this way unless the method size is defined in the class OrderedSinglyLinkedList
		for (int index = 0; index<list.size(); index++)
			System.out.print(list.get(index) + "\t");
		System.out.println();
		
		
		// use an iterator to traverse the list- more efficient O(n)
		Iterator <String> myItr = list.iterator();
		while (myItr.hasNext())
			System.out.println (myItr.next());
		
		// is 'tom' in the list?
		if (list.indexOf("tom")!= -1)
			System.out.println("tom is in the list");
		else
			System.out.println("tom is not in the list");
		
		
		// create a list of Pairs
		OrderedSinglyLinkedList<Pair<Integer>> pairList = new OrderedSinglyLinkedList<> ();
	
		// add two pairs to the list
		pairList.add(new Pair<Integer>(2,5));
		pairList.add(new Pair<Integer>(10,100));
		pairList.add(new Pair<Integer>(7,20));
		
		// get the first pair and display it
		Pair<Integer> firstPair = pairList.get(0);
		System.out.println(firstPair);
		
		// display all the pairs
		System.out.println(pairList);
		
		// add a new pair and print the new list
		pairList.add (new Pair<Integer> (1,1));
		System.out.println(pairList);
		
		// remove the second pair from the list (pair at index 1)
		pairList.remove(1);
		System.out.println(pairList);
		
	}
}



