package Demo1234;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.util.InputMismatchException;
import java.util.Iterator;
import java.util.Scanner;

import project_Dependencies.OrderedSinglyLinkedList;
import project_Dependencies.Pair;
import project_Dependencies.Student;

public class Main {
	 private static final int RECSIZE = 92;
	static RandomAccessFile raf = null; // Your random-access file reference
	static Scanner sc = new Scanner(System.in);
	static File file;
	static Scanner TextFile;
	static OrderedSinglyLinkedList<Pair<Integer>> list=null; //the list of students
	static String rafName;
	static OrderedSinglyLinkedList<Pair<Integer>> delRecs=null;//the list of deleted IDs 
	static int delrecCount=0;
	static boolean rafMade=false;
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
	        boolean running = true;

	        while (running) {
	            System.out.println("\n===== Student Manager Menu =====");
	            System.out.println("1: Make a random-access file");
	            System.out.println("2: Display a random-access file");
	            System.out.println("3: Build the index");
	            System.out.println("4: Display the index");
	            System.out.println("5: Retrieve a record");
	            System.out.println("6: Modify a record");
	            System.out.println("7: Add a record");
	            System.out.println("8: Delete a record");
	            System.out.println("9: Exit");
	            System.out.print("Enter your choice: ");

	           // boolean vaildString= true;
	            
	            
	          String   choice= sc.nextLine().trim();   // consume leftover newline
	            
	           if(!is1Digit(choice)) {
	        	   
	        	   System.out.println("Invaild choice");
	        	   continue;
	           }
	            
	            char choiceChar= choice.charAt(0);

	            switch (choiceChar) {
	                case '1':
	                	System.out.println("Enter an input file name: ");
	            		String fileName = sc.nextLine().trim();
	            		InputStream in = File_12.class.getResourceAsStream(fileName);
	            		
	            		
	            		 if(in==null) {
		                    	System.out.println(fileName+"  (No such file or directory)");
		                    	//if student doesn't exsit we restart the loop
		                    	continue;
		                    	}
	            		
	            		
	            		
	                    System.out.print("Enter name for output File: ");
	                    String filename = sc.nextLine().trim();
	                    File file = new File(filename);
	                   
	                    if(filename.isBlank()) {
	                    	System.out.println("empty String bud");
	                    	continue;
	                    }
	                    try {
	                    	if(!file.exists()) {
	                    	TextFile= new Scanner(in);
	                    	
	                    	rafName= filename;
	                        raf = new RandomAccessFile(filename, "rw");
	                        build();
	                        
	                        System.out.println("Random-access file created/opened successfully!");
	                        rafMade= true;
	                        }else {
	                        	
	                        	file.delete();
	                        	TextFile= new Scanner(in);
		                    	
		                    	rafName= filename;
		                        raf = new RandomAccessFile(filename, "rw");
		                        build();
		                        System.out.println("Random-access file created/opened successfully!");
		                        rafMade= true;
	                        	
	                        	
	                        	
	                        }
	                    } catch (IOException e) {
	                        System.out.println("Error creating file: " + e.getMessage());
	                    }
	                    break;

	                case '2':
	                	
                       System.out.println("Enter the Name of your Random Access File: ");
	                    
	                    String name = sc.nextLine().trim();
	                    if(name.isBlank()) {
	                    	System.out.println("Empty String can't lead to RAF");	                    	
	                    	continue;
	                    }
	                	
	                	if(!rafMade) {
	                		
	                		
	                		System.out.println("Make Random Access file first:");
	                		continue;
	                	}
	                	
	                	
	                   
	                        
	                    File test = new File(name);
	                    
	                    if(test.exists()&&list==null) {
	                    	 try {
								raf = new RandomAccessFile(test, "rw");
								
								Student student = new Student();
								int startRecord=0;
								//the record iteration of records ends when we reach here 
								int endRecord= 5;
								//this the total amount 
								long totalRecords = raf.length()/RECSIZE;
								
								for(int i =startRecord; i<endRecord;i++) {
									raf.seek(i*RECSIZE);
									student.readFromFile(raf);
									System.out.println(student);
									
									
								}
								
								//while loop for case 2 
								boolean isChoicing = true;
								
								startRecord= startRecord+5;
								endRecord= endRecord+5;
								
								while(isChoicing) {
								
								System.out.print("Enter N (for next 5 records), A (for all remaining records), M(for main\r\n"
										+ "menu):");
								String choice1 = sc.nextLine().trim();
								
								if(choice1.equalsIgnoreCase("N")) {
									
									Student student2 = new Student();
									
									
									
									
									for(int i =startRecord; i<endRecord;i++) {
										
										if(i==(int)totalRecords) {
											System.out.println("No more Records to read");
											break;
										}
										raf.seek(i*RECSIZE);
										student2.readFromFile(raf);
										System.out.println(student2);
										
										
									}
									startRecord= startRecord+5;
									endRecord= endRecord+5;
									
									
								}else if(choice1.equalsIgnoreCase("M")) {
									//we go back to the main Menu 
									isChoicing = false;
								}else if(choice1.equalsIgnoreCase("A")) {
									//we show all the remaining records 
                                      Student student3 = new Student();
									for(int i =startRecord; i<(int)totalRecords;i++) {
										
										if(i==(int)totalRecords) {
											isChoicing = false;
										}
										raf.seek(i*RECSIZE);
										student3.readFromFile(raf);
										System.out.println(student3);
										
										
									}
									
									
									
									
									
								}
								
									
								}//the brace for the while block goes here 
								}catch (FileNotFoundException e) {
								// TODO Auto-generated catch block
								e.printStackTrace();
							} catch (IOException e) {
								// TODO Auto-generated catch block
								e.printStackTrace();
							}
	                    	
	                    }
	                    else if(test.exists()&&list!=null) {
	                    	
	                    	
	                    	 try {
	                    		  rebuildIndex(rafName);
									raf = new RandomAccessFile(test, "rw");
									
									Student student = new Student();
									int startRecord=0;
									//the record iteration of records ends when we reach here 
									int endRecord= 5;
									//this the total amount 
									long totalRecords = raf.length()/RECSIZE;
									
									for(int i =startRecord; i<endRecord;i++) {
										boolean canPrint= false;
										Iterator<Pair<Integer>>listy = list.iterator();
										raf.seek(i*RECSIZE);
										student.readFromFile(raf);
										while(listy.hasNext()) {
											
											if(listy.next().getFirst()==student.getID()) {
												
												canPrint=true;
											}
										}
										
										if(canPrint) {
											System.out.println(student);
										
										}
										
										
										
									}
									
									//while loop for case 2 
									boolean isChoicing = true;
									
									startRecord= startRecord+5;
									endRecord= endRecord+5;
									
									while(isChoicing) {
									
									System.out.print("Enter N (for next 5 records), A (for all remaining records), M(for main\r\n"
											+ "menu):");
									String choice1 = sc.nextLine().trim();
									
									if(choice1.equalsIgnoreCase("N")) {
										
										Student student2 = new Student();
										
										
										
										
										for(int i =startRecord; i<endRecord;i++) {
											boolean canPrint= false;
											Iterator<Pair<Integer>>listy = list.iterator();
											if(i==(int)totalRecords) {
												System.out.println("No more Records to read");
												break;
											}
											raf.seek(i*RECSIZE);
											student2.readFromFile(raf);
											while(listy.hasNext()) {
												
												if(listy.next().getFirst()==student2.getID()) {
													
													canPrint=true;
												}
											}
											
											if(canPrint) {
												System.out.println(student2);
											
											}
											
											
										}
										startRecord= startRecord+5;
										endRecord= endRecord+5;
										
										
									}else if(choice1.equalsIgnoreCase("M")) {
										//we go back to the main Menu 
										isChoicing = false;
									}else if(choice1.equalsIgnoreCase("A")) {
										//we show all the remaining records 
										
	                                      Student student3 = new Student();
										for(int i =startRecord; i<(int)totalRecords;i++) {
											boolean canPrint= false;
											Iterator<Pair<Integer>>listy = list.iterator();
											
											if(i==(int)totalRecords) {
												isChoicing = false;
											}
											
											raf.seek(i*RECSIZE);
											student3.readFromFile(raf);
                                            while(listy.hasNext()) {
												
												if(listy.next().getFirst()==student3.getID()) {
													
													canPrint=true;
												}
											}
                                            if(canPrint) {
											System.out.println(student3);
                                            }
											
											
										}
										
										
										
										
										
									}
									
										
									}//the brace for the while block goes here 
									}catch (FileNotFoundException e) {
									// TODO Auto-generated catch block
									e.printStackTrace();
								} catch (IOException e) {
									// TODO Auto-generated catch block
									e.printStackTrace();
								}
	                    	
	                    	
	                    	
	                    	
	                    	
	                    	
	                    	
	                    	
	                    	
	                    	
	                    	
	                    	
	                    	
	                    	
	                    	
	                    	
	                    }
	            else {
	                    	System.out.println("RAF doesn't exsit");
	                    	break;
	                    	
	                    	
	                    	
	                    }
	                        
	                        // TODO: call your method to read/display students here
	                   
	                    break;

	                case '3':
	                	if(!rafMade) {
	                		System.out.println("Make a Random Access File First: ");	                	
	                		continue;
	                	}
	                    System.out.println("Give me the name of the RAF: ");
	                    String choice3= sc.nextLine().trim();
	                    
	                   
	                    
	                    File testing = new File(choice3);
	                    
	                    
	                    if(testing.exists()&&list==null) {
	                    	 rafName= choice3;
	                    	///this is the Orginal creation of the list 
	                    	
	                    	
	                    	//we loop throgh all are records and give them a 
	                    	try {
								raf = new RandomAccessFile(testing, "rw");
								
								long totalRecords = raf.length()/RECSIZE;
								
								Student student4 = new Student();
								list= new OrderedSinglyLinkedList();
								//this for Debugging we will not use this in the final program 
								//String[] names = new String[10];
								
								for(int x=0;x<totalRecords;x++) {
									raf.seek(x*RECSIZE);
									student4.readFromFile(raf);
									
									list.add(new Pair(student4.getID(),x));
								//	names[x]= student4.getFirst()+" "+student4.getLast();
									
								}
								//o(n)
						//		 Iterator<Pair<Integer>> listy = list.iterator();
						//		int counter =0;
						//		while(listy.hasNext()) {
						//			System.out.println(" "+listy.next());
						//			
						//			counter++;
						//		}
								
								System.out.println("Index is built successfully: ");
								
							} catch (FileNotFoundException e) {
								System.out.println(rafName+" Don't exsit");
								e.printStackTrace();
							} catch (IOException e) {
								// TODO Auto-generated catch block
								e.printStackTrace();
							}
	                    	
	                    	
	                    }else if (list!=null) {
	                    	rebuildIndex(rafName);
	                    	System.out.println("Index is built successfully: ");
	                    }
	                    
	                    else {
	                    	
	                    	System.out.println("RAF doesn't exsit: ");
	                    	
	                    }
	                    
	                   
	                    // TODO: call your method to build index
	                    break;

	                case '4':
	                	if(list==null) {
	                		
	                		System.out.println("No index build:");
	                		break;
	                	}else {
	                		
	                		
	                		rebuildIndex(rafName);
	                		
	                		
	                		//try starts here
	                		try {
	                		
	                		System.out.println("Enter the starting ID or -1 for the entire index: ");
	                		
	                		String ID = sc.nextLine().trim();
	                		if(ID.contentEquals("-1")) {
	                			
	                			Iterator<Pair<Integer>>listy= list.iterator();
	                			
	                			while(listy.hasNext()) {
	                			
	                			System.out.println(listy.next());
	                			
	                			
	                			}
	                			
	                			
	                		}else {
	                			
	                			int num =  Integer.parseInt(ID);
	                			
	                		
	                			Iterator <Pair<Integer>> myItr = list.iterator();
	                			
	                			int counter=0;
	                			int startNum;
	                			boolean found =false;
	                			
	                			Pair<Integer>firstPair=null;
	                			while(myItr.hasNext()) {
	                				//we use iterator to traverse the list 
	                				//we then get the pair object in each part of the list we know this is valid  because 
	                				
	                				
	                				// I did this with get(counter) this would have traversed the list going through the nodes manually 
	                			Pair<Integer>myPair=myItr.next();
	                			
	                			if(myPair.getFirst()==num) {
	                				firstPair= myPair;
	    
	                				found= true;
	                				break;
	                				
	                			}
	                			
	                			
	                			
	                				
	                			}
	                			
	                			
	                			if(found==false) {
	                				
	                				System.out.println(num+" is a invalid ID");
	                				
	                				break;
	                			}else {
	                				System.out.println("Displaying index...");
	                				Iterator <Pair<Integer>> ITR = list.iterator();
	                				System.out.println(firstPair);
	                				
	                				while(ITR.hasNext()) {
	                					Pair<Integer>pair = ITR.next();
	                					if(pair==firstPair) {
	                						
	                						
	                						continue;
	                					}
	                					
	                					
	                					System.out.println(pair);
	                					
	                				}
	                				
	                			}
	                			
	                			
	                			
	                			
	                			
	                			
	                			
	                			
	                		}
	                		
	                		//ends here 
	                		}catch(NumberFormatException e) {
	                			
	                			System.out.println("You didn't put a ID number");
	                			
	                			break;
	                		}
	                	}
	                  //  System.out.println("Displaying index...");
	                    // TODO: call your method to display index
	                    break;

	                case '5':
	                	///Review Case 5 
	                	
	                	
	                	try {
	                		
	                		
	                		if(list==null) {
		                		
		                		System.out.println("Build index first!");
		                		break;
		                		
		                	}
	                	else {
	                		rebuildIndex(rafName);
	                		
	                		
	                int retrieveId = intData("Enter student ID number:");
	                    
	                    
	                    Iterator <Pair<Integer>> ITR = list.iterator();
	                    
	                    Student student5 = new Student();
	                    
	                    boolean found = false;
	                    
	                    while(ITR.hasNext()) {
	                    	Pair<Integer>pair= ITR.next();
	                    	
	                    	if(pair.getFirst()==retrieveId) {
	                    		raf.seek(pair.getSecond()*RECSIZE);
	                    		
	                    		student5.readFromFile(raf);
	                    		
	                    		System.out.println(student5);
	                    		found=true;
	                    		
	                    		break;
	                    		
	                    	}
	                    	
	                    }
	                    
	                    if(found==false) {
	                    	
	                    	System.out.println(retrieveId+" Is a invaild ID");
	                    }
	                    
	                	
	                	}
	                    
	            }catch(NumberFormatException e ) {
	            	
	            	
	            	System.out.println("Invalid agurment");
	            }
	                	catch(InputMismatchException r) {
	            	System.out.println("Not a vaild aguremnt");
	            	break;
	            	
	            	
	            } catch (IOException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
	                    
	                    System.out.println("Retrieving record...");
	                    
	                    
	                    // TODO: call your method to retrieve student by ID
	                    break;

	                case '6':
	                	
	                	try {
	                	if(list==null) {
	                		
	                		System.out.println(" You havn't build the index yet");
	                		break;
	                	}else {
	                		rebuildIndex(rafName);
	                		boolean innerSwitch=true;
	                	
	                    
	                    int modifyId = intData("Enter record ID to modify: ");
	                   
	                   Iterator<Pair<Integer>>pairs= list.iterator();
	                    
	                    Student student6 = new Student();
	                    
	                    boolean idFound=false;
	                    
	                    int index=0;
	                    while(pairs.hasNext()) {
	                    	//this looks for the pairs and see if any of the ID's in the Pair object is equal to what the user enter 
	                    	Pair<Integer>pair= pairs.next();
	                    	if(pair.getFirst()==modifyId) {
	                    		
	                    		idFound= true;
	                    		index= pair.getSecond();
	                    		
	                    		break;
	                    		
	                    	}
	                    	
	                    }
	                    
	                    if(idFound==false) {
	                    	System.out.println("ID not found try again");
	                    	
	                    	break;
	                    	
	                    }
	                    File DBS = new File(rafName);
	                    raf = new RandomAccessFile(DBS, "rw");
	                    raf.seek(index*RECSIZE);
						student6.readFromFile(raf);
						System.out.println(student6);
	                    
	                    
	                    while(innerSwitch) {
	                    
	                    System.out.println("1- Change the first name: ");
	                    
	                    
	                    System.out.println("2- Change the last name: ");
	                    
	                    
	                    System.out.println("3- Change the GPA: ");
	                    
	                    
	                    System.out.println("4- Done: ");
	                    System.out.println("Enter a choice: ");
	                    String choice2 =  sc.nextLine().trim();
	                    if(!is1Digit(choice2)) {
	                    	//this checks if a agurment is 1 digit and it checks for blanks
	                    	continue;
	                    }
	                    char choice2Char= choice2.charAt(0);
	                    
	                    switch(choice2Char) {
	                    
	                    case '1':
	                    	//This method we are going to change the name by getting the index of the pair object we found 
	                    	boolean vaild= false;
	                    	String newName="";
	                    	
	                    	while(vaild==false) {
	                    	System.out.println("Enter first name: ");
	                    	newName= sc.nextLine().trim();
	                    	if(!newName.isBlank()) {
	                    		vaild= true;
	                    	}
	                    	}
	                    	raf.seek(index*RECSIZE);
	                    	student6.readFromFile(raf);
	                    	System.out.println("Before "+student6);
	                    	
	                    	
	                    	
	                    	student6.setFirst(newName);
	                    	raf.seek(index*RECSIZE);
	                    	student6.writeToFile(raf);
	                    	
	                    	
	                    	//for Debugging 
	                    	raf.seek(index*RECSIZE);
	                    	student6.readFromFile(raf);
	                    	System.out.println("After "+student6);
	                    	
	                    	
	                    	
	                    	
	                    break;
	                    case '2':
	                    	boolean vaild2= false;
	                    	String lastName="";
	                    	while(!vaild2) {
	                    	System.out.println("Enter last name: ");
	                    	lastName= sc.nextLine().trim();
	                    	if(!lastName.isBlank()) {
	                    		vaild2= true;
	                    	}
	                    	
	                    	}
	                    	raf.seek(index*RECSIZE);
	                    	student6.readFromFile(raf);
	                    	System.out.println("Before "+student6);
	                    	
	                    	
	                    	
	                    	
	                    	student6.setLast(lastName);
	                    	raf.seek(index*RECSIZE);
	                    	
	                    	student6.writeToFile(raf);
	                    	
	                    	raf.seek(index*RECSIZE);
	                    	student6.readFromFile(raf);
	                    	System.out.println("After "+student6);
	                    	
	                    	
	                    	
		                    break;
		                    
                          case '3':
                        	  try {
                        		  
                            
                        	  double gpa= doubleData("Enter new GPA:");
                        	  
                        	 
  	                    	raf.seek(index*RECSIZE);
  	                    	student6.readFromFile(raf);
  	                    	System.out.println("Before "+student6);
  	                    	
  	                    	student6.setGPA(gpa);
  	                    	raf.seek(index*RECSIZE);
  	                    	student6.writeToFile(raf);
  	                    	
  	                     	raf.seek(index*RECSIZE);
	                    	student6.readFromFile(raf);
	                    	
	                    	System.out.println("After "+student6);
	                    	
  	                    	
  	                    	
  	                    	
                        	  }catch(InputMismatchException e) {
                        		  System.out.println(e.getMessage());
                        		  System.out.println("Invalid GPA.");
                        		   
                        		    break;
                        		  
                        		  
                        	  }
                        	  
                        	  
	                    	
	                    	
		                    break;
		                    
                          case '4':
                        	  
                        	                      	
  	                    	innerSwitch= false;
  		                    break;
  		                    
  		                  default:
  		                	 System.out.println("Invaild agurment");  
  		                	  break;
	                    
	                    
	                    
	                    
	                    }
	                    
	                    
	                    
	                    
	                	}
	                	}
	                	}catch(InputMismatchException e) {
	                		
	                		System.out.println("Input is not vaild for modifying ID ");
	                		
	                	    break;
	                		
	                		
	                	} catch (FileNotFoundException e) {
							// TODO Auto-generated catch block
							e.printStackTrace();
						} catch (IOException e) {
							// TODO Auto-generated catch block
							e.printStackTrace();
						}
	                    
	                    
	                    System.out.println("Modifying record...");
	                    // TODO: call your method to modify student
	                    break;

	                case '7':
	                	if(list==null) {
	                		
	                		 System.out.println("Havn't build a list");
	                		 
	                		 break;
	                		
	                	}
	                	try {
	                		rebuildIndex(rafName);
	                		String fName;
	                		String LName=null;
	                		int ID=-1;
	                		double GPA=0.0;
	                		//Loop for name validation
	                		do {
	                	System.out.println("Enter first name: ");
	                	
	                	 fName = sc.nextLine().trim();
	                	 
	                	 if(fName.isBlank()) {
	                		 
	                		 continue;
	                	 }
	                	
	                	System.out.println("Enter last name: ");
	                	
	                	 LName = sc.nextLine().trim();
	                	 
                          if(LName.isBlank()) {
	                		 
	                		 continue;
	                	 }
	                	 
	                	 ID = intData("Enter ID: ");
	                     GPA = doubleData("Enter GPA: ");}while(fName.isBlank()||LName.isBlank());
	                	
	                	
	                	Student student7 = new Student();
	                	//this will be DBS2 when we see that this works
	                	File DBS = new File(rafName);
	                	
	                	boolean dup= false;
	                	
	                	raf = new RandomAccessFile(DBS, "rw");
	                	
	                	int endRec= (int) (raf.length()/RECSIZE);             	
	                	Iterator<Pair<Integer>>pairs = list.iterator();
	                
	                	
	                	while(pairs.hasNext()) {
	                		
	                		
	                		
	                		
	                		Pair<Integer>pairInfo= pairs.next();
	                		
	                		if(pairInfo.getFirst()==ID) {
	                			
	                			dup= true;
	                		}
	                		
	                		
	                		
	                	}
	                	
	                	
	                	if(dup==true) {
	                		System.out.println("No  dupliciate ID allowed ");
	                		
	                		break;
	                	}
	                	
	                	
	                	
	                	raf.seek(endRec * RECSIZE);
	                	
	                	
	                	
                       student7.setData(fName, LName, ID, GPA);
                       
                       student7.writeToFile(raf);
                       
                   list.add(new Pair(student7.getID(),endRec));
                       rebuildIndex(rafName);
	                	
	                	
	                	
	                	
	                	
	                	}catch(InputMismatchException e) {
	                		
	                		System.out.println("Invaild input for gpa or ID");
	                		
	                		break;
	                		
	                	} catch (FileNotFoundException e) {
							System.out.println("DBS was not found");
						} catch (IOException e) {
							// TODO Auto-generated catch block
							e.printStackTrace();
						}
	                	
	                	
	                	
	                   
	                    // TODO: call your method to add a student
	                    break;

	                case '8':
	                	if(list==null) {
	                		
	                		System.out.println("List is not build");
	                		
	                		break;
	                	}
	                	
	                	
	                	try{rebuildIndex(rafName);
	                   
	                    boolean foundID= false;
	                    
	                    int deleteId = intData("Enter record ID to delete: ");
	                   // int deleteId = sc.nextInt();
	                    
	                   
	                    Iterator<Pair<Integer>>pairtoDelete= list.iterator();
	                    
	                    raf = new RandomAccessFile(rafName, "rw");
	                    
	                    while(pairtoDelete.hasNext()) {
	                    	
	                    	Pair<Integer>del = pairtoDelete.next();
	                    	
	                    	if(del.getFirst()==deleteId) {
	                    		
	                    		
	                    		///a boolean is not enough since we need to know the first time we delete a record so we can make it not 
	                    		///null for a check in the build index method 
	                    		delrecCount= delrecCount+1;
	                    	//	raf.seek(del.getSecond()*RECSIZE);
	                    		
	                    	
	                    		
	                    		if(delrecCount==1) {
	                    			
	                    			delRecs= new OrderedSinglyLinkedList();
	                    		}
	                    		//this adds to the deleted records 
	                    		delRecs.add(new Pair(del.getFirst(),del.getSecond()));
	                    		
	                    	    pairtoDelete.remove();
	                    		foundID = true; 
	                    		
	                    	}
	                    	
	                    }
	                    
	                    if(foundID==false) {
	                    	
	                    	System.out.println("ID is invaild ");
	                    	break;
	                    }else {
	                    	System.out.println( deleteId+" has been deleted");
	                    	rebuildIndex(rafName);
	                    	
	                    	
	                    }
	                    
	                    // TODO: call your method to delete student
	                    
	                	}catch(NumberFormatException e) {
	                		System.out.println("Invalid agurment");
	                		
	                	} catch (FileNotFoundException e) {
							// TODO Auto-generated catch block
							e.printStackTrace();
						}
	                    break;

	                case '9':
	                    running = false;
	                    System.out.println("Exiting program. Goodbye!");
	                    break;

	                default:
	                    System.out.println("Sorry Invaild Choice");
	            }
	        }

	        try {
	            if (raf != null) raf.close();
	        } catch (IOException e) {
	        	//to be more specific about your Exception to make sure nothing crash
	            System.out.println("Error closing file: " + e.getMessage());
	        }

	        sc.close();
	    }
	
	
	public static void rebuildIndex(String fileName) {
		File testing = new File(fileName);
        
       
        //this gets rid of everything in the old list and makes a new one 
        if(testing.exists()&&delRecs!=null) {
        	
        	
        	list= new OrderedSinglyLinkedList();
        	
        	//we loop throgh all are records and give them a 
        	try {
				raf = new RandomAccessFile(testing, "rw");
				
				long totalRecords = raf.length()/RECSIZE;
				
				Student student4 = new Student();
			
				
				
				
				for(int x=0;x<totalRecords;x++) {
					Iterator<Pair<Integer>>deletedPairs= delRecs.iterator();
					boolean add = true;
					raf.seek(x*RECSIZE);
					student4.readFromFile(raf);
					while(deletedPairs.hasNext()) {
						if(student4.getID()==deletedPairs.next().getFirst()) {
							add=false;
							break;
						}
						
					
					}
					if(add) {
					list.add(new Pair(student4.getID(),x));
					
					}
					
					//names[x]= student4.getFirst()+" "+student4.getLast();
					
				}
				
			//	 Iterator<Pair<Integer>> listy = list.iterator();
			//		int counter =0;
				//	while(listy.hasNext()) {
					//	System.out.println(names[counter]+" "+listy.next());
						
				//		counter++;
				//	}
				
				
				
				
				
				
		
		
		
	}catch(FileNotFoundException  e) {
		
		
		
		
	} catch (IOException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
        }else if(testing.exists()&&delRecs==null) {
        	
        	
        	
        	
        	
        }
	}
	//this is a method to take in int agurments 
	public static int intData(String prompt) {
	    String sdata="";
	    int data=0;
	    boolean running= true;
		while(running) {
			try{System.out.println(prompt);
			 sdata  = sc.nextLine().trim();
			 if(sdata.isBlank()) {
				 
				 throw new  NumberFormatException("Can't have a empty vaule");
			 }
			 data= Integer.parseInt(sdata);
			 running = false;
			
			 
			}catch(NumberFormatException e) {
				System.out.println(e.getMessage());
				
			}
			 
		}
		
		return data;
		
		
	}
	public static double doubleData(String prompt) {
	    String sdata="";
	    double data=0;
	    boolean running= true;
		while(running) {
			try{System.out.println(prompt);
			 sdata  = sc.nextLine().trim();
			 if(sdata.isBlank()) {
				 
				 throw new  NumberFormatException("Can't have a empty vaule");
			 }
			 data= Double.parseDouble(sdata);
			 running = false;
			
			 
			}catch(NumberFormatException e) {
				System.out.println(e.getMessage());
				
			}
			 
		}
		
		return data;
		
		
	}
	
	public static boolean is1Digit(String inputSrg) {
		//this method returns false if the digit is not one not 1 digit or not digit at all 
		              
		
		String input= inputSrg.trim();
		if(input.isBlank()) {
			
			return false;
		}
		if(input.length()!=1) 
		
		{return false;
			}
		char index0= input.charAt(0);
		return Character.isDigit(index0);
		
		
		
		
	}
	
	 public static void build ()throws IOException {
	    	Student student = new Student();
	    	while (TextFile.hasNext()) {
	    		student.readFromTextFile(TextFile);
	    		//System.out.println(student);
	    		student.writeToFile(raf);	
	    	}
	    }
	 
	 
		 
	 }
	

	
		
		
		
	
	
	


