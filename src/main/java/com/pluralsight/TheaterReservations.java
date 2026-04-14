package com.pluralsight;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class TheaterReservations {
    static void main() {
        Scanner userInput = new Scanner(System.in);
        String lastName;
        String firstName;
        int ticketAmounts;
        LocalDate reservationDate;

        String userDate = userInput.nextLine();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/dd/yyyy");
        reservationDate = LocalDate.parse(userDate, formatter);
        ;

        System.out.println(reservationDate.format(formatter));



    }

}
