package busResv;

import java.util.ArrayList;
import java.util.Scanner;

public class BusDemo {
    public static void main(String[] args) {
        ArrayList<Bus> buses = new ArrayList<>();
        ArrayList<Booking> bookings = new ArrayList<>();

        buses.add(new Bus(1,true,2));
        buses.add(new Bus(2,false,50));
        buses.add(new Bus(3,true,48));

        Scanner scanner = new Scanner(System.in);
        int userOpt = 1;

        for(Bus b : buses) b.displayBusInfo();

        while(userOpt == 1) {
            System.out.println("Enter 1 to Book and 2 to Exit");
            userOpt = scanner.nextInt();

            if(userOpt == 1) {
                scanner.nextLine(); // consume newline
                System.out.print("Enter name of passenger: ");
                String name = scanner.nextLine();

                System.out.print("Enter bus number: ");
                int busNo = scanner.nextInt();

                scanner.nextLine(); // consume newline
                System.out.print("Enter date (dd-mm-yyyy): ");
                String date = scanner.nextLine();

                Booking booking = new Booking(name, busNo, date);

                if(booking.isAvailable(bookings, buses)) {
                    bookings.add(booking);
                    System.out.println("Booking confirmed!");
                } else {
                    System.out.println("Sorry, bus is full. Try another bus or date.");
                }
            }
        }
        scanner.close();
    }
}
