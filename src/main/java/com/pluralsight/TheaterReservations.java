package com.pluralsight;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class TheaterReservations {
    static void main() {
//        First we need to grab the userinput and declare our variable types.
        Scanner userInput = new Scanner(System.in);
        String[] fullName;
        String lastName;
        String firstName;
        int ticketAmounts;
        LocalDate reservationDate;
//        Here we go ahead and initialize this variable because it will be used as our formatter
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/dd/yyyy");

//        Now that our variables are all set up, we need to go ahead and prompt the user for their input;
        System.out.println("Please enter your name (FirstName, LastName): ");
//        Here we take the userInput, remove any spaces at the beginning or end, and then split the string at the whitespace before passing each individual name into the array
        fullName = userInput.nextLine().strip().split("\\s+");
//          Now that the values are separated into an array like this, we can go ahead and pass the first as the first name, and last as the last name
//        This prevents having to worry about any finicky users who either have really long names or just think they're funny
        firstName = fullName[0];
        lastName = fullName[fullName.length - 1];

//        That looks good! Now what we're going to do is go ahead and collect the date from the user
        System.out.print("What date will you be coming (MM/dd/yyyy): ");
        String userDate = userInput.nextLine();
        reservationDate = LocalDate.parse(userDate, formatter);

        System.out.print("How many tickets would you like? (#): ");
        ticketAmounts = Integer.parseInt(userInput.nextLine());

        System.out.printf("%d tickets reserved for %s under %s, %s", ticketAmounts, reservationDate.format(formatter), firstName, lastName);





    }

}
