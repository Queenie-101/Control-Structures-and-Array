
//input library
import java.util.Scanner;

class Main2 {
    public static void main(String[] args) {
        // scanner object
        Scanner input = new Scanner(System.in);
        System.out.println("Enter your name:");
        String name = input.nextLine();
        System.out.println("Hello " + name + " welcome to my program");
        // close the input object
        input.close();
    }
}