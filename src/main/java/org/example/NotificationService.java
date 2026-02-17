package org.example;

import org.springframework.stereotype.Component;
import java.util.Scanner;

@Component
public class NotificationService {
    public void sendNotification(String message){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Send notification? (y/n): ");
        String response = scanner.nextLine();

        if (response.equalsIgnoreCase("y")) {
            System.out.println("NOTIFICATION: " + message);
        } else {
            System.out.println("Notification cancelled.");
        }
    }
}


