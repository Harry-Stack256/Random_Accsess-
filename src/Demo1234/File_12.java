package Demo1234;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.NoSuchElementException;
import java.util.Scanner;
import java.lang.*;


public class File_12 {
	//make data member private so that you can only access it through it's 
    //methods
	
	
	public static class Node<T>{
		private T data;
		private Node<T>next=null;
		
		
		
		public Node(T data) {
			
			this.data = data;
		}
			
		public T getData() {
			return data;
		}
		public void setData(T data) {
			this.data = data;
		}
		public Node<T> getNext() {
			return next;
		}
		public void setNext(Node<T> next) {
			this.next = next;
		}
		@Override
		public String toString() {
			return "";
		}
		
	}
	private static Node<String>head=null;
	private static int ITEMS;
	private static ArrayList<String>people= new ArrayList();
public  static void main(String[] args) throws FileNotFoundException {
		try {
		Scanner scanner = new Scanner(System.in);
		Scanner fileScanner;
		System.out.println("Give me a File");
		
		
		String fileName = scanner.nextLine().trim();
		InputStream in = File_12.class.getResourceAsStream(fileName); 
		InputStream in2 = File_12.class.getResourceAsStream(fileName); 
		
		
		BufferedReader reader = new BufferedReader(new InputStreamReader(in));
		
		String line; 
		
		ArrayList<String>token = new ArrayList();
		while((line=reader.readLine())!=null) {
			
			
			String[]lineList= line.split(" ");
			
			for(int x=0;x<lineList.length;x++) {
				
				token.add(lineList[x]);
			
			}
				
			}
		
		for(int x=0;x<token.size();x++) {
			System.out.print(token.get(x)+" ");
		}
		
		System.out.println();
			
			
		
		
		
		reader.close();
		
		
		
		
		if(in2 != null) {
			System.out.println(fileName+" exsit yay");
			
		}else {
			System.out.println("File don't exsit");
			
		}
		fileScanner = new Scanner(in2);
		
		//keeps track of the array indices
		int COUNTER=0;
		while(fileScanner.hasNext()) {
			String next= fileScanner.next();
			if(!(next.contentEquals(" "))) {
				
				people.add(next);
				ITEMS++;
			}else {
				ITEMS++;
			}
			COUNTER++;
			
			}
		
		for(int x=0; x<ITEMS;x++) {
			System.out.println(people.get(x));
		}
		
		fileScanner.close();
		try {
			in.close();
			
		} catch(FileNotFoundException p ) {
			System.out.print("There is no file man ");
		}
		catch (IOException e) {
			// TODO Auto-generated catch block
			System.out.println("Input/ Output Problem");
		}
		
}
		
		catch(ArrayIndexOutOfBoundsException y) {
			System.out.println("Out of bounds buddy");
			
		}
		catch(NoSuchElementException e ) {
			System.out.println("No Such Element");
			
		}
		catch(IllegalArgumentException u) {
			System.out.println("Illegal Agurment Man");
		}catch(Exception e ) {
			
			System.out.println("Genral error");
		}
		
	
		
		

	}
	public static void insertNode(int postion, String data) {
		
		if(head==null) {
			Node<String>newNode= new Node(data);
			head=newNode;
		}else {
			Node<String>newNode= new Node(data);
			int counter =0;
			Node<String>temp=head;
			Node<String>prev= new Node("Dummy");
			prev.next = head;
			while(temp!=null) {
				if(counter==postion&&postion==0) {
					Node<String>prevhead= head;
					head = newNode;
					newNode.next= prevhead;
					return;
				}else if(counter==postion) {
					
					if(prev.next.data.contentEquals("hello")) {
						Node<String>prevNext= prev.next;//this perserves the odd next
						prev.next= newNode;
						newNode.next= prevNext;
						
					}
					return;
					
					
					
					
				}else {
					prev = prev.next;
					temp= temp.next;
					counter++;
				}
				
			}
			//this would handle the tail 
			if(prev.data.contentEquals("hello")) {
				prev.next= newNode;
			}
		}
		
	}

}
