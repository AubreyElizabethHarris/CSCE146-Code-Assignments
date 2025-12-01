//Written by Aubrey Harris
import java.util.Scanner;
public class FrontEnd
{
	public static void main(String[] args)
	{
		System.out.println("Welcome to the Sheep Scheduler.");
		boolean doQuit = true;
		Scanner kb = new Scanner(System.in);
		SheepScheduler schedule;
		//Main loop
		while(doQuit) {
			//ensures heap will not hold items from an old list
			schedule = new SheepScheduler();
			System.out.println("Please enter the name of the sheep file you would like to read.");
			String fileName = kb.next();
			schedule.readFile(fileName);
			System.out.println("This is the schedule we created for you:");
			schedule.makeSchedule();
			System.out.println("Would you like to run it again? Enter \'Yes\' to do so.");
			String quit = kb.next();
			if(!quit.equalsIgnoreCase("Yes"))
				doQuit = false;
		}
		System.out.println("Program has ended.");
	}
}
