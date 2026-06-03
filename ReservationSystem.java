import java.util.*;

public class ReservationSystem {

    private ArrayList<passenger> bookedPassengers = new ArrayList<>();
    private Queue<passenger> waitingList = new LinkedList<>();
    private HashMap<Integer, passenger> passengerMap = new HashMap<>();

    private final int MAX_SEATS = 5;
    private final int MAX_WAITING = 3;

    private int pnrCounter = 1000;

    public void bookTicket(String name, int age) {

        int pnr = ++pnrCounter;

        passenger p = new passenger(pnr, name, age);

        if (bookedPassengers.size() < MAX_SEATS) {

            bookedPassengers.add(p);
            passengerMap.put(pnr, p);

            System.out.println("\nTicket Confirmed");
            System.out.println(p);

        } else if (waitingList.size() < MAX_WAITING) {

            waitingList.add(p);

            System.out.println("\nSeats Full!");
            System.out.println("Added to Waiting List");
            System.out.println(p);

        } else {

            System.out.println("\nBooking Rejected!");
            System.out.println("Waiting List Full.");
        }
    }

    public void cancelTicket(int pnr) {

        passenger p = passengerMap.get(pnr);

        if (p == null) {
            System.out.println("Passenger Not Found");
            return;
        }

        bookedPassengers.remove(p);
        passengerMap.remove(pnr);

        System.out.println("\nTicket Cancelled");
        System.out.println(p);

        if (!waitingList.isEmpty()) {

            passenger next = waitingList.poll();

            bookedPassengers.add(next);
            passengerMap.put(next.pnr, next);

            System.out.println("\nWaiting Passenger Confirmed");
            System.out.println(next);
        }
    }

    public void searchTicket(int pnr) {

        passenger p = passengerMap.get(pnr);

        if (p != null) {
            System.out.println("\nPassenger Found");
            System.out.println(p);
        } else {
            System.out.println("Passenger Not Found");
        }
    }

    public void viewPassengers() {

        if (bookedPassengers.isEmpty()) {
            System.out.println("No Confirmed Passengers");
            return;
        }

        System.out.println("\nConfirmed Passengers");

        for (passenger p : bookedPassengers) {
            System.out.println(p);
        }
    }

    public void viewWaitingList() {

        if (waitingList.isEmpty()) {
            System.out.println("Waiting List Empty");
            return;
        }

        System.out.println("\nWaiting List");

        for (passenger p : waitingList) {
            System.out.println(p);
        }
    }
}