
package com.mycompany.poe_part_one;
import java.util.Scanner;

public class POE_part_one {

    public static void main(String[] args) {
  


        Scanner input = new Scanner(System.in);
        Login login = new Login();
        
        // Registration loop - repeats until all details correct
        while (true) {
            System.out.println("REGISTRATION");
            System.out.print("Enter valid South African cell number: ");
            String cellNumber = input.nextLine();
            
            System.out.print("Enter username: ");
            String username = input.nextLine();
            
            System.out.print("Enter password: ");
            String password = input.nextLine();
            
            String message = login.registerUser(username, password, cellNumber);
            System.out.println(message);
            
            if (message.equals("User has been registered successfully")) {
                break; // Exit loop only on success
            } else {
                System.out.println("Please try again.\n");
            }
        }
        
        // Login section
        System.out.println("\nLOGIN");
        System.out.print("Enter username: ");
        String loginUsername = input.nextLine();
        
        System.out.print("Enter password: ");
        String loginPassword = input.nextLine();
        
        String loginMessage = login.returnLoginStatus(loginUsername, loginPassword);
        System.out.println(loginMessage);
        
        input.close();
    }
} 
    

