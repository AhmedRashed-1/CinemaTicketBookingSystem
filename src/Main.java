
import java.util.Scanner;

public class Main {

    public static void displaySeats(char[][] seats) {

        for (int i = 0; i < seats.length; i++) {

            for (int j = 0; j < seats[i].length; j++) {
                System.out.print(seats[i][j] + " ");
            }

            System.out.println();
        }
    }

    public static void bookSeat(char[][] seats, Scanner sc) {

        System.out.print("Enter seat number: ");
        int seat = sc.nextInt();

        int row = seat / 10;
        int column = seat % 10;

        if (row < 1 || row > 5 || column < 1 || column > 6) {
            System.out.println("Invalid Seat.");
        }

        else if (seats[row - 1][column - 1] == 'X') {
            System.out.println("Seat is already booked.");
        }

        else {
            seats[row - 1][column - 1] = 'X';
            System.out.println("Seat booked successfully.");
        }
    }

    public static void cancelBooking(char[][] seats, Scanner sc) {

        System.out.print("Enter seat number: ");
        int seat = sc.nextInt();

        int row = seat / 10;
        int column = seat % 10;

        if (row < 1 || row > 5 || column < 1 || column > 6) {
            System.out.println("Invalid Seat.");
        }

        else if (seats[row - 1][column - 1] == 'O') {
            System.out.println("Seat is not booked.");
        }

        else {
            seats[row - 1][column - 1] = 'O';
            System.out.println("Booking cancelled.");
        }
    }

    public static void showMovies(String[] movies) {

        for (int i = 0; i < movies.length; i++) {
            System.out.println((i + 1) + ". " + movies[i]);
        }
    }

    public static void showSeatStatus(char[][] seats) {

        int booked = 0;
        int available = 0;

        for (int i = 0; i < seats.length; i++) {

            for (int j = 0; j < seats[i].length; j++) {

                if (seats[i][j] == 'X') {
                    booked++;
                }

                else {
                    available++;
                }
            }
        }

        System.out.println("Booked Seats: " + booked);
        System.out.println("Available Seats: " + available);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        char[][] seats = new char[5][6];

        String[] movies = {
                "Superman", "Avatar", "Minecraft", "Inside Out", "F1"
        };

        for (int i = 0; i < seats.length; i++) {

            for (int j = 0; j < seats[i].length; j++) {
                seats[i][j] = 'O';
            }
        }

        int choice;

        do {

            System.out.println("2. Book Seat");
            System.out.println("3. Cancel Booking");
            System.out.println("4. Show Movies");
            System.out.println("5. Show Seat Status");
            System.out.println("0. Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    displaySeats(seats);
                    break;

                case 2:
                    bookSeat(seats, sc);
                    break;

                case 3:
                    cancelBooking(seats, sc);
                    break;

                case 4:
                    showMovies(movies);
                    break;

                case 5:
                    showSeatStatus(seats);
                    break;

                case 0:
                    System.out.println("Goodbye!");
                    break;

                default:
                    System.out.println("Invalid Choice.");
            }

        } while (choice != 0);
    }
}
