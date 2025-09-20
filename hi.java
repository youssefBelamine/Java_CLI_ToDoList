import java.util.Scanner;

public class hi {
    public static void main(String arg[]) {

        // Scanner myObj = new Scanner(System.in); // Create a Scanner object

        // while (true) {
        //     System.out.print("Enter username: ");
        //     String userName = myObj.nextLine(); // Read user input
        //     if (userName.equals("Youssef") || userName.equals("youssef")) {
        //         System.out.println("Hello " + userName); // Output user input
        //         break;
        //     } else {
        //         System.out.println("Wrong name\nTry again"); // Output user input
        //     }
        // }
    for (int i = 0; i < 100; i++){
        System.out.print("-");
    }

    System.out.print("\n");
    
    for (int i = 0; i < 100; i++){
        if (i == 0 || i == 9 || i == 39 || i == 69 || i == 99){
            System.out.print("|");
            continue;
        }

        if (i == 2){
            System.out.print("ID");
            i++;
        }
        else if (i == 11){
            System.out.print("Title");
            
        }
        else if (i == 41){
            System.out.print("Description");
        }
        else if (i == 71){
            System.out.print("Time");
        }

        System.out.print(" ");
    }
    System.out.print("\n");
    for (int i = 0; i < 100; i++){
        System.out.print("-");
    }
    }

}
