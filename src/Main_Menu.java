import swiftbot.SwiftBotAPI;
import java.util.Scanner;

public class Main_Menu { //Main method
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		task7dance task7dance = new task7dance(); // Linking the task7dance
		Back_Page Back_Page = new Back_Page(); // Linking the Back_Page

		try {
			SwiftBotAPI swiftBotAPI = new SwiftBotAPI();

			System.out.println("Welcome to Maan Kafori's Y1 Computer Science Task 7 Dance Assignment game!");
			System.out.println("You will be presented with the following instructions.");

			String name = ""; // Variable to store Student Name
			String studentID = ""; //Variable to store Student ID
			String play = ""; // Variable to enable user to continue playing

			while (true) {
				System.out.println("Enter Student Name:"); // Allow user to enter name
				name = scanner.nextLine();
				if (name.matches("[a-zA-Z]+")) { // Allow user to input name either with caps or without caps
					break;
				} 
				else {
					System.out.println("Error: Please enter letters only for the Student Name.");
				}
			}

			while (true) {
				System.out.println("Enter Student ID:"); // Allow user to enter numbers
				studentID = scanner.nextLine();
			if (studentID.matches("\\d{7}")) { //Checking if the input provided by the user consists entirely of digits, and only 7 digits long
					break;
				} 
				else {
					System.out.println("Inavlid ID, Student ID's are 7 digit long!"); // Allow user to only enter numbers
				}
			}

			while (true) {
				System.out.println("Enter Y to continue:"); //Do you want to continue playing?
				play = scanner.nextLine();
				if (play.equalsIgnoreCase("Y")) {
					break;
				} 
				else {
					System.out.println("Error: Please enter 'Y' to continue."); // Allow user to only input Y
				}
			}

			task7dance.startProgram(swiftBotAPI, true);

		} 
		catch (ExceptionInInitializerError e) {
			System.err.println("Error: An instance of the SwiftBot API seems to already be running. Please close any other instances of the API and try again.");
			e.printStackTrace();
			System.exit(1);
		}
	}
}
