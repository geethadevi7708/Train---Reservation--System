import java.util.Scanner;

public class main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ReservationSystem rs = new ReservationSystem();

        while (true) {

            System.out.println("\n===== TRAIN RESERVATION SYSTEM =====");
            System.out.println("1. Book Ticket");
            System.out.println("2. Cancel Ticket");
            System.out.println("3. Search Ticket");
            System.out.println("4. View Confirmed Passengers");
            System.out.println("5. View Waiting List");
            System.out.println("6. Exit");

            System.out.print("Enter Choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:

                    sc.nextLine();

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Age: ");
                    int age = sc.nextInt();

                    rs.bookTicket(name, age);
                    break;

                case 2:

                    System.out.print("Enter PNR Number: ");
                    int pnr = sc.nextInt();

                    rs.cancelTicket(pnr);
                    break;

                case 3:

                    System.out.print("Enter PNR Number: ");
                    int searchPnr = sc.nextInt();

                    rs.searchTicket(searchPnr);
                    break;

                case 4:

                    rs.viewPassengers();
                    break;

                case 5:

                    rs.viewWaitingList();
                    break;

                case 6:

                    System.out.println("Thank You!");
                    sc.close();
                    System.exit(0);
                    break;

                default:

                    System.out.println("Invalid Choice");
            }
        }
    }
}