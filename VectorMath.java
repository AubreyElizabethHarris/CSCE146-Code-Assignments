/*
 * Written by Aubrey Harris
 */
//Packages
import java.util.Scanner;

public class VectorMath {

	public static void main(String[] args) {
		Scanner kb = new Scanner(System.in);
		String userEntered = " ";
		System.out.println("Welcome to the Vector Math Program");
		//Main body, loop-back
		while (!userEntered.equals("d"))
		{
			System.out.println("Enter \"a\" to add two vectors"
					+ "\n Enter \"b\" to subtract two vectors"
					+ "\n Enter \"c\" to find the magnitude of a vector"
					+ "\n Enter \"d\" to quit the program");
			userEntered = kb.next();
			if(userEntered.equals("a")) {
				addVectors(kb);
			}
			if(userEntered.equals("b")) {
				subtractVectors(kb);
			}
			if(userEntered.equals("c")) {
				magnitudeVector(kb);
			}
		}
		System.out.print("Program closed");
	}
	//Method: creates all vectors
	//FIXED: user input that is not a double will prompt an error and need to be re-done
	public static double[] createVector(Scanner kb, int size)
	{
		double[] vector = new double[size];
		System.out.println("Enter vector with values in a column: ");
		for (int i = 0; i < size; i++) {
			boolean quit = true;
			while(quit) {
				String x = kb.nextLine();
				if(!x.contains(".")) {
					System.out.println("Invalid input. Please input a double.");
				}
				else {
					try {
						vector[i] = Double.parseDouble(x);
						quit = false;
					}
					catch(Exception e) {
						System.out.println("Invalid input. Please input a double.");
					}
				}
			}
		}
		System.out.println("Vector made.");
		return vector;
	}
	//Method: adds two vectors
	//FIXED: vector prints out full math operation
	public static void addVectors(Scanner kb)
	{
		System.out.println("Enter sizes of vectors: ");
		int size = kb.nextInt();
		kb.nextLine();
		if(size < 1) {
			System.out.println("Invalid size. Try again.");
			return;
		}
		double[] vArray = createVector(kb, size);
		double[] uArray = createVector(kb, size);
		System.out.println("Results:");
		printVector(vArray);
		System.out.println("+");
		printVector(uArray);
		System.out.println("=");
		for (int i = 0; i < size; i++) {
			System.out.print(vArray[i]+uArray[i]+"\n");
		}
	}
	//Method: subtracts two vectors
	//FIXED: vector prints out full math operation
	public static void subtractVectors(Scanner kb)
	{
		System.out.println("Enter sizes of vectors: ");
		int size = kb.nextInt();
		kb.nextLine();
		if(size < 1) {
			System.out.println("Invalid size. Try again");
			return;
		}
		double[] vArray = createVector(kb, size);
		double[] uArray = createVector(kb, size);
		System.out.println("Results:");
		printVector(vArray);
		System.out.println("-");
		printVector(uArray);
		System.out.println("=");
		for (int i = 0; i < size; i++) {
			System.out.print(vArray[i]-uArray[i]+"\n");
		}
	}
	//Method: finds the magnitude of one vector
	public static void magnitudeVector(Scanner kb)
	{
		System.out.println("Enter size of vector: ");
		int size = kb.nextInt();
		kb.nextLine();
		if(size < 1) {
			System.out.println("Invalid size. Try again");
			return;
		}
		double[] vArray = createVector(kb, size);
		double mag = 0;
		for (int i = 0; i < size; i++) {
			mag += vArray[i]*vArray[i];
		}
		System.out.print("Results:\n"+Math.sqrt(mag)+"\n");
	}
	public static void printVector(double[] vArray)
	{
		for(int i = 0; i < vArray.length; i++) {
			System.out.println(vArray[i]);
		}
	}

}
