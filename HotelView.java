 import java.util.Scanner;

 public class HotelView {

    Scanner sc = new Scanner(System.in);

    void showMenu() {

        System.out.println("\n===== HOTEL MANAGEMENT SYSTEM =====");
        System.out.println("1. Display Rooms");
        System.out.println("2. Search Room");
        System.out.println("3. Book Room");
        System.out.println("4. Check Out");
        System.out.println("5. Delete Room");
        System.out.println("6. Exit");
    }

    int getChoice() {
        System.out.print("Enter Choice: ");
        return sc.nextInt();
    }

    int getRoomNo() {
        System.out.print("Enter Room Number: ");
        return sc.nextInt();
    }

    String getCustomerName() {
        sc.nextLine();
        System.out.print("Enter Customer Name: ");
        return sc.nextLine();
    }

    void displayRooms(Room[] rooms, int count) {

        System.out.println("\nRoom Details");

        for (int i = 0; i < count; i++) {

            System.out.println(
                    "Room No: " + rooms[i].roomNo +
                    " | Type: " + rooms[i].roomType +
                    " | Status: " +
                    (rooms[i].booked ? "Booked" : "Available") +
                    " | Customer: " +
                    (rooms[i].booked ? rooms[i].customerName : "-")
            );
        }
    }

    void showMessage(String msg) {
        System.out.println(msg);
    }
}
