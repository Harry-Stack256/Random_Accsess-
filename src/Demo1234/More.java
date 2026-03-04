package Demo1234;

import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Random;
import java.util.Scanner;

import project_Dependencies.OrderedSinglyLinkedList;

public class More {

	public static void main(String[] args)throws FileNotFoundException {
		System.out.println("Enter an output File");
		
		OrderedSinglyLinkedList<String> list = new OrderedSinglyLinkedList<> ();
		
		list.add("Hi");
		try (Scanner input = new Scanner(System.in)) {
			String fileName= input.nextLine().trim();
			PrintWriter fout = new PrintWriter (fileName);
			
			
			print(fout ,57);
		}
	
	
	}
	public static void print(PrintWriter fout,int i) {
		Random num = new Random();
		
		for(int x=0;x<i;x++) {
			
			int random = num.nextInt(100);
			
			if((x+1)%5==0) {
				fout.println();
			}
			fout.print(random);
		}
		fout.close();
	}

}
