import java.util.Scanner;

public class App
{
    public static void main(String[] args)
    {
        // Prepare the keyboard for reading
        Scanner keyboard = new Scanner(System.in);
        // Create an array that is big enough to hold three names
        String[] names = new String[3];
        // Read the names from the keyboard
        for(int i = 0; i < names.length; i++) {
            System.out.print("Enter a name: ");
            names[i] = keyboard.nextLine();
        }
        System.out.println("The names that you entered are: ");
        // Display the names that we read
        for(int i = 0; i < names.length; i++) {
            System.out.println("Index " + i + ": " + names[i]);
        }
    }
}