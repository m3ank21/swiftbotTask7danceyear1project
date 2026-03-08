import swiftbot.SwiftBotAPI;
import java.awt.image.BufferedImage;
import swiftbot.ImageSize;
import javax.imageio.ImageIO;
import javax.security.auth.login.FailedLoginException;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class task7dance { //Class instance of task7dance
	static String[] hexValues = new String[10]; // Stores the hex values as a string
	static int imageCount = 0; // Variable to keep track of the count of images taken
	static final int MAX_SPEED = 100; // Maximum speed for SwiftBot

	public static void startProgram(SwiftBotAPI API, boolean pressed) { // Check if the button is pressed if not the program won't start
		if (!pressed)
			return;
		boolean danceCompleted = false; // Tells user dance completed

		while (!danceCompleted) {
			System.out.println("Scanning QR Code"); // Enable QR code to be scanned

			String decodedText = getQRcode(API);
			System.out.println("QR Code result: " + decodedText); // Displays QR code value generated
			// Display hexadecimal number
			String hexNumber = decodedText;

			// Display Hexadecimal numbers and check if they are hex valid
			addToHexValues1(hexNumber);

			// Convert hexadecimal to binary, octal, and decimal
			String binary = convertHexToBinary(hexNumber);
			String octal = convertHexToOctal(hexNumber);
			int decimal = convertHexToDecimal(hexNumber);
			colour(decimal);

			System.out.println("Binary: " + binary);
			System.out.println("Octal: " + octal);
			System.out.println("Decimal: " + decimal);

			// Calculate speed based on hexadecimal number
			int speed = calculateSpeed(hexNumber, MAX_SPEED); //Calculate Max speed
			UnderlightsColouring(decimal, API);

			// Perform dance based on binary
			task7dance(binary, speed, API);

			// Set danceCompleted to true to exit the loop
			danceCompleted = true;

			// Completing the dance, execute Back_Page
			Back_Page.endProgram2(API);
		}
	}

	private static void addToHexValues1(String hexValue) {
		// Regular expression to match valid hexadecimal characters
		String hexPattern = "[0-9a-fA-F]+"; // Allow hex values from 0 to 9 and A-F

		// Check if the hexValue is valid and return valid QR code
		if (hexValue.matches(hexPattern)) {
			for (int i = 0; i < hexValues.length; i++) {
				if (hexValues[i] == null) {
					hexValues[i] = hexValue;
					break;
				}
			}
		} 
		else {
			System.out.println("Invalid hexadecimal value: " + hexValue); // Display error if entered incorrect value ofhexadecimal
		}
	}

	// Method to add hexadecimal value and sort them
	private static void addToHexValues(String hexValue) {
		for (int i = 0; i < hexValues.length; i++) {
			if (hexValues[i] == null) {
				hexValues[i] = hexValue;
				break;
			}
		}
	}

	// Calculates colour based on decimal value
	private static void colour(int decimal) {

	}

	// Method to get the QR code and decode it
	public static String getQRcode(SwiftBotAPI API) {
		try {
			BufferedImage img = API.getQRImage();
			String decodedText = API.decodeQRImage(img);
			if (!decodedText.isEmpty()) {
				return decodedText;
			}
		}
		catch (IllegalArgumentException e) {
			e.printStackTrace();
		}
		return "empty";
	}

	// Convert hexadecimal string to binary
	public static String convertHexToBinary(String hexString) {
		int decimal = Integer.parseInt(hexString, 16);
		return Integer.toBinaryString(decimal);
	}

	// Convert hexadecimal string to octal
	public static String convertHexToOctal(String hexString) {
		int decimal = Integer.parseInt(hexString, 16);
		return Integer.toOctalString(decimal);
	}

	// Convert hexadecimal string to decimal
	public static int convertHexToDecimal(String hexString) {
		return Integer.parseInt(hexString, 16);
	}

//Calculate colours  based on decimal value
	public static void UnderlightsColouring(int decimal, SwiftBotAPI API) {
		int red = decimal; // Calculates red colour
		System.out.println("Red value: " + red); // Displays red colour

		int green = (red % 80) * 3; // Calculates green colour
		System.out.println("Green value: " + green); // Display green colour
		int blue = Math.max(green, decimal); // Calculates blue colour
		System.out.println("Blue value: " + blue); // Display blue colour

		int[] convertColour = { red, green, blue }; // Method to calculate RGB together as one colour
		API.fillUnderlights(convertColour);
		System.out.println("(Red " + red + " green " + green + " blue " + blue + ")");
	}

	// Calculate speed based on Octal conversion
	public static int calculateSpeed(String hexNum, int maxSpeed) {
		String octNumStr = convertHexToOctal(hexNum);
		int octNum = Integer.parseInt(octNumStr, 10);

		if (octNum < 50) { // Calculate if octal number less than 50
			return octNum + 50; // Calculate octal number and add 50
		} 
		else if (octNum > maxSpeed) { //Calculate if octal number greater than 50
			return maxSpeed;
		} 
		else {
			return octNum;
		}
	}

//Enable SwiftBot to move based on speed
	public static void task7dance(String binary, int speed, SwiftBotAPI API) {
		for (char c : binary.toCharArray()) {
			if (c == '0') { // Calculates the SwiftBot to spin if value equal to 0.
				spin(API);
			} 
			else if (c == '1') { // Calculates the SwiftBot to move forward if value equal to 1.
				try {
					moveForward(speed, API);
				} 
				catch (FailedLoginException e) {
					e.printStackTrace();
				}
			} 
			else {
				System.out.println("Invalid instruction: " + c); // Error message if no values are included.
			}
		}
		// Disable under-lights after dancing
		API.disableUnderlights();
	}

	// Enable SwiftBot to spin
	public static void spin(SwiftBotAPI API) {
		System.out.println("Robot spinning...");
		try {
			API.move(-100, 100, 1000); // Method for Robot to spin
		} 
		catch (Exception e) {
			System.out.println("Error while spinning: " + e.getMessage());
		}
	}

	// Enable SwiftBot to move forward at certain speed
	public static void moveForward(int speed, SwiftBotAPI API) throws FailedLoginException {
		System.out.println("Robot moving forward at speed: " + speed);
		try {
			BufferedImage img = API.takeStill(ImageSize.SQUARE_144x144);
			SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd_HHmmssSSS"); // Include milliseconds in the pattern
			String timestamp = sdf.format(new Date());
			File imageFile = new File("/home/pi/Documents/" + timestamp + ".jpg");
			ImageIO.write(img, "jpg", imageFile);
			imageCount++;
			System.out.println("Image saved: " + imageFile.getAbsolutePath());
			System.out.println("Total images taken: " + imageCount);
		} 
		catch (IOException e1) {
			e1.printStackTrace();
		}
	}
}