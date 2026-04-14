package com.pluralsight;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class TheaterReservations {
    public static void main(String[] args) {
        Scanner myScanner = new Scanner(System.in);

        System.out.println("Please enter your name: ");
        String fullName = myScanner.nextLine().trim();

        String[] firstLastName = fullName.split(" ");
        String firstName = firstLastName[0];
        String lastName = firstLastName[1];

        System.out.println("What date will you be coming? (MM/dd/yyyy): ");
        String dateComing = myScanner.nextLine();

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/dd/yyyy");
        LocalDate date = LocalDate.parse(dateComing, formatter);

        System.out.println("How many tickets would you like?: ");
        int ticketAmount = myScanner.nextInt();

        System.out.println("  ");

        if (ticketAmount == 1) {
            System.out.println(ticketAmount + " ticket reserved for " + date + " under " + lastName + ", " + firstName);
        } else {
            System.out.println(ticketAmount + " tickets reserved for " + date + " under " + lastName + ", " + firstName);
        }

        myScanner.close();





    }
}
