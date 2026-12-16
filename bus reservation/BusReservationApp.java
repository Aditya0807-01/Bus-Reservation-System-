import java.util.Scanner;

public class BusReservationApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ReservationSystem system = new ReservationSystem();

        boolean running = true;

        System.out.println("\n==================================");
        System.out.println("       BUS RESERVATION SYSTEM");
        System.out.println("==================================");

        while (running) {

            System.out.println("\n1. Display All Buses");
            System.out.println("2. Search Bus");
            System.out.println("3. Sort Buses By Fare");
            System.out.println("4. Sort Buses By Available Seats");
            System.out.println("5. Book Seat");
            System.out.println("6. View Waiting Queue");
            System.out.println("7. Exit");

            System.out.print("\nEnter Your Choice: ");

            String choice = sc.nextLine();

            switch (choice) {

                case "1":

                    system.displayBuses();

                    break;

                case "2":

                    System.out.print(
                        "Enter Bus Number, Source or Destination: "
                    );

                    String search = sc.nextLine();

                    Bus result = system.searchBus(search);

                    if (result != null) {

                        System.out.println("\nBus Found!");

                        System.out.println(result);

                    } else {

                        System.out.println("Bus Not Found!");
                    }

                    break;

                case "3":

                    system.sortBusesByFare();

                    break;

                case "4":

                    system.sortBusesBySeats();

                    break;

                case "5":

                    System.out.print("Enter Passenger ID: ");

                    String id = sc.nextLine();

                    System.out.print("Enter Passenger Name: ");

                    String name = sc.nextLine();

                    System.out.print("Enter Bus Number: ");

                    String busNo = sc.nextLine();

                    if (id.trim().isEmpty()
                            || name.trim().isEmpty()
                            || busNo.trim().isEmpty()) {

                        System.out.println(
                            "Please enter all passenger details."
                        );

                    } else {

                        system.bookSeat(id, name, busNo);
                    }

                    break;

                case "6":

                    system.displayWaitingQueue();

                    break;

                case "7":

                    running = false;

                    System.out.println(
                        "\nThank You For Using Bus Reservation System!"
                    );

                    break;

                default:

                    System.out.println(
                        "Invalid Choice! Please Select 1 to 7."
                    );
            }
        }

        sc.close();
    }
}