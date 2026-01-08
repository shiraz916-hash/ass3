//Shiraz turgeman and Tehila Dayan 208250662_212633507

package assig3_3;

import java.util.Scanner;

public class Main  {

	public static void main(String[] args) throws InterruptedException{
		System.out.println("Please Type How Many Salads To Prepare:");
		Scanner scan = new Scanner(System.in);
		final int numOfSaladsToPrepare = scan.nextInt();
		System.out.println("Preparing " + numOfSaladsToPrepare + " Salads...");
		
SlicerMachine machine = new SlicerMachine(numOfSaladsToPrepare);
		
		CucumbersThread cucumbers = new CucumbersThread(machine);
		OnionThread onion = new OnionThread(machine);
		TomatoesThread tomatoes = new TomatoesThread(machine);
		SlicerThread slicer = new SlicerThread(machine);
		
		cucumbers.start();
		onion.start();
		tomatoes.start();
		slicer.start();
		
		cucumbers.join();
		onion.join();
		tomatoes.join();
		slicer.join();
		
		System.out.println("Done");
		scan.close();
	}

}