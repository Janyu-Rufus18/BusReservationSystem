package busResv;

import java.util.*;
import java.text.ParseException;
import java.text.SimpleDateFormat; 

public class Booking {
    String passengerName;
    int busNo;
    Date date;

    public Booking(String passengerName, int busNo, String dateInput) {
        this.passengerName = passengerName;
        this.busNo = busNo;
        SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy");

        try {
            this.date = dateFormat.parse(dateInput);
        } catch (ParseException e) {
            e.printStackTrace();
        }
    }

    public boolean isAvailable(ArrayList<Booking> bookings, ArrayList<Bus> buses) {
        int capacity = 0;
        for(Bus bus : buses) {
            if(bus.getBusNo() == busNo) {
                capacity = bus.getCapacity();
            }
        }

        int booked = 0;
        for(Booking b : bookings) {
            if(b.busNo == busNo && b.date.equals(date)) {
                booked++;
            }
        }

        return booked < capacity;
    }
}
