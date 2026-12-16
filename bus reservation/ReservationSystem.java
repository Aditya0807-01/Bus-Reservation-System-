import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedList;
import java.util.Queue;

public class ReservationSystem {

    private ArrayList<Bus> buses = new ArrayList<>();

    private Queue<Passenger> waitingQueue = new LinkedList<>();

    
    public ReservationSystem() {

        buses.add(new Bus("B101", "Raipur", "Bhilai",
                "08:00 AM", 100, 5));

        buses.add(new Bus("B102", "Raipur", "Bhilai",
                "10:30 AM", 120, 8));

        buses.add(new Bus("B103", "Durg", "Raipur",
                "01:00 PM", 150, 3));

        buses.add(new Bus("B104", "Bhilai", "Bilaspur",
                "04:30 PM", 250, 0));

        buses.add(new Bus("B105", "Raipur", "Nagpur",
                "07:00 PM", 450, 2));
    }

    
    public void displayBuses() {

        System.out.println("\n========== AVAILABLE BUSES ==========");

        for (Bus bus : buses) {
            System.out.println(bus);
        }
    }

    
    public Bus searchBus(String searchText) {

        for (Bus bus : buses) {

            if (bus.getBusNo().equalsIgnoreCase(searchText)
                    || bus.getSource().equalsIgnoreCase(searchText)
                    || bus.getDestination().equalsIgnoreCase(searchText)) {

                return bus;
            }
        }

        return null;
    }

    
    public void sortBusesByFare() {

        buses.sort(Comparator.comparingDouble(Bus::getFare));

        System.out.println("\nBuses Sorted By Fare:");

        displayBuses();
    }

    
    public void sortBusesBySeats() {

        buses.sort(
            Comparator.comparingInt(Bus::getSeatsAvailable).reversed()
        );

        System.out.println("\nBuses Sorted By Available Seats:");

        displayBuses();
    }

    
    public void bookSeat(String passengerId,
                         String passengerName,
                         String busNo) {

        Bus selectedBus = null;

        for (Bus bus : buses) {

            if (bus.getBusNo().equalsIgnoreCase(busNo)) {

                selectedBus = bus;
                break;
            }
        }

        if (selectedBus == null) {

            System.out.println("Bus not found!");
            return;
        }

        if (selectedBus.getSeatsAvailable() > 0) {

            selectedBus.setSeatsAvailable(
                selectedBus.getSeatsAvailable() - 1
            );

            Passenger passenger = new Passenger(
                passengerId,
                passengerName,
                selectedBus.getBusNo(),
                "CONFIRMED"
            );

            System.out.println("\nBooking Successful!");
            System.out.println(passenger);

            System.out.println(
                "Remaining Seats: " +
                selectedBus.getSeatsAvailable()
            );

        } else {

            Passenger passenger = new Passenger(
                passengerId,
                passengerName,
                selectedBus.getBusNo(),
                "WAITING"
            );

            waitingQueue.offer(passenger);

            System.out.println("\nNo seats available!");

            System.out.println(
                "Passenger added to waiting queue."
            );

            System.out.println(
                "Queue Position: " + waitingQueue.size()
            );
        }
    }

    
    public void displayWaitingQueue() {

        if (waitingQueue.isEmpty()) {

            System.out.println("\nWaiting Queue is Empty.");

            return;
        }

        System.out.println("\n========== WAITING QUEUE ==========");

        int position = 1;

        for (Passenger passenger : waitingQueue) {

            System.out.println(
                position + ". " + passenger
            );

            position++;
        }
    }
}