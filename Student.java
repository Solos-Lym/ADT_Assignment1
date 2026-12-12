/*
    Name: Solos Lymkhanakhom 
    Student ID: 690755911
    Assignment: Tutorial 2 Abstract Data
    “I wrote this code myself and did not use generative AI to produce any part of it.”
*/


import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException; 
import java.util.Vector; 
import java.util.StringTokenizer;


public class Student{
	
	// Create Dynamic array List (private)
	private static Vector<String> sid = new Vector<>();		
	private static Vector<String> fname = new Vector<>();
	private static Vector<String> lname = new Vector<>(); 

	public static void main (String[] args)
	throws FileNotFoundException{

		Vector<String> header = new Vector<>();

		// Read csv file
		File csv = new File(args[1]);
		Scanner doc = new Scanner(csv); 
		int count = 0; 														// Initialize line number

		// Loop reading file 
		while (doc.hasNextLine()){

			// Setting variable before tokenize and storage values 
			String line = doc.nextLine();		
			
			
			if(count<7){

				header.addElement(line);									// Header

			}
			else{														// Skip first 7 line  
				
				StringTokenizer student = new StringTokenizer(line, ",");	// Tokenized columns by delimeter
				String no = student.nextToken().trim();
				String id = student.nextToken().trim();
				String fn = student.nextToken().trim();
				String ln = student.nextToken().trim();

				// Store in different vectors 
				sid.addElement(id); 
				fname.addElement(fn);
				lname.addElement(ln); 
				
			}

			count++; 								

		}

		doc.close();									// Close scanner 

		// Using sort

		if(args[0].equals("-n") || args[0].equals("--number")){			// Sort by student number 

			BubbleSort(sid); 
			Print(header, sid, fname, lname);

		}
		else if(args[0].equals("-f") || args[0].equals("--firstname")){	// Sort by first name

			SelectionSort(fname);
			Print(header, sid, fname, lname);

		}
		else if (args[0].equals("-l") || args[0].equals("--lastname")){	// Sort by last name

			InsertionSort(lname);
			Print(header, sid, fname, lname);
		}
	
	}
	
	// Sorting method  
	public static void BubbleSort(Vector<String> a){

		int size = a.size();

		for (int i = 0; i < size-1; i++){					// Iterate for n-1 times 

			for (int j = 0; j < size-i-1; j++){				// Iterate for index at i time

				if(a.get(j).compareTo(a.get(j+1))>0){		// Neighbor comparison 

					Swap(j, j+1);							// Swap neighbor

				}
			}
		}
	}

	public static void SelectionSort(Vector<String> a){

		int size = a.size(); 
		
		for (int i = 0; i < size-1; i++){					// Iterate for n-1 times

			int min = i;									// Assign minimum value index 

			for (int j = i+1 ; j < size; j++){				// Iterate comparison index to compare with minimum   

				if(a.get(j).compareTo(a.get(min))<0){		// Compare minimum and next number

					min = j;
				}
												
			}

			Swap(i,min);									// Swap minimum index
		}
	}

	public static void InsertionSort(Vector<String> a){

		int size = a.size(); 

		for (int i = 1; i < size; i ++){						// Iterate unsorted portion start index 

			for (int j=i; j > 0; j--){							// Iterate sort portion backward

				if(a.get(j).compareTo(a.get(j-1))<0){				// Compare first unsort to sort portion 

					Swap(j,j-1);								// Swap if unsort less than sort
				}
			}
		}				
	}


	// Print method 
	public static void Print(Vector<String> h, Vector<String> a, Vector<String> b, Vector<String> c){

		for(int i = 0; i < h.size(); i++){

			System.out.println(h.get(i));

		}

		System.out.println("Student ID" + "\t" + "First Name" + "\t" + "Last Name");

		for(int i =0; i < a.size(); i++){

			System.out.println(a.get(i) + "\t" + b.get(i) + "\t" + c.get(i));

		}

	}


	// Swap mehod for change index number
	public static void Swap(int a, int b){			// a and b are index number 

		// Swap ID
		String swapid = sid.get(a);					
		sid.set(a, sid.get(b)); 
		sid.set(b, swapid); 

		// Swap Fname 
		String swapf = fname.get(a);
		fname.set(a, fname.get(b));
		fname.set(b, swapf);

		// Swap Lname
		String swapl = lname.get(a);
		lname.set(a, lname.get(b));
		lname.set(b, swapl);

	}

}
