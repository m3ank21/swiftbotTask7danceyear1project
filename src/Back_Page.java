import swiftbot.SwiftBotAPI;
import swiftbot.Button;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;

public class Back_Page {
	static boolean yPressed = false; // Enable user when pressed Y to continue

	public static void main(String[] args) {
		SwiftBotAPI API = new SwiftBotAPI();
		endProgram2(API);
	}

	public static void endProgram2(SwiftBotAPI API) {
		System.out.println("Thank you for playing!");
		System.out.println("Press Y to continue or X to terminate");

		// Disable Button X and Y if needed
		API.disableButton(Button.X);
		API.disableButton(Button.Y);

		// Enable Button Y
		API.enableButton(Button.Y, () -> {
			System.out.println("Y button pressed"); // Trigger a touch that user enabled Y
			// Assuming task7dance is another class where startProgram(API) is defined
			API.disableButton(Button.Y); // Disable Button Y after it's pressed
			task7dance.startProgram(API, true); // Start the program with Y pressed
		});

		// Enable Button X
		API.enableButton(Button.X, () -> {
			System.out.println("X button pressed");
			API.disableButton(Button.X); // Disable Button X after it's pressed
			// Write, shuffle, and sort hexadecimal values before exiting
			writeShuffleAndSortHexValues(API); // Write, shuffle, and sort hexadecimal values
			System.out.println("Exiting program. Goodbye!");
			System.exit(0);
		});
	}

	public static void writeShuffleAndSortHexValues(SwiftBotAPI API) {
		File file = new File("/home/pi/Documents/hexadecimal_values.txt"); // Updates text file with hexadecimal values and images taken
		try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
			writer.write("Number of images taken: " + task7dance.imageCount); // Calculates how many images taken
			writer.newLine();

			// Print hexadecimal values before sorting
			System.out.println("Hexadecimal values before sorting:");
			for (String hex : task7dance.hexValues) {
				if (hex != null) {
					System.out.println(hex);
				}
			}

			// Shuffle the hexadecimal values
			Collections.shuffle(Arrays.asList(task7dance.hexValues));

			// Sort the hexadecimal values
			Arrays.sort(task7dance.hexValues, (s1, s2) -> {
				if (s1 == null && s2 == null)
					return 0;
				if (s1 == null)
					return 1;
				if (s2 == null)
					return -1;
				return s1.compareToIgnoreCase(s2);
			});

			// Print hexadecimal values after sorting
			System.out.println("\nHexadecimal values after sorting:");
			for (String hex : task7dance.hexValues) {
				if (hex != null) {
					System.out.println(hex);
				}
			}

			// Write all sorted hexadecimal values
			for (String hex : task7dance.hexValues) {
				if (hex != null) {
					writer.write(hex); // Writes them into the next line
					writer.newLine();
				}
			}
			System.out.println("Hexadecimal values written to file: " + file.getAbsolutePath());
		} 
		catch (IOException e) {
			System.out.println("Error writing to file: " + e.getMessage());
		}
	}
}
