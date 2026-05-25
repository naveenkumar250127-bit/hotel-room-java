public class Main {
    public static void main(String[] args) {

        HotelController controller = new HotelController(20);
        HotelView view = new HotelView();

        controller.addRoom(101, "Deluxe");
        controller.addRoom(102, "AC");
        controller.addRoom(103, "Non-AC");
        controller.addRoom(104, "Suite");

        while (true) {

            view.showMenu();

            int choice = view.getChoice();

            switch (choice) {

                case 1:

                    view.displayRooms(
                            controller.getRooms(),
                            controller.getCount());
                    break;

                case 2:

                    int searchRoom = view.getRoomNo();

                    Room room = controller.searchRoom(searchRoom);

                    if (room != null)
                        view.showMessage("Room Found");
                    else
                        view.showMessage("Room Not Found");

                    break;

                case 3:

                    int bookRoom = view.getRoomNo();
                    String customer = view.getCustomerName();

                    view.showMessage(
                            controller.bookRoom(bookRoom, customer));

                    break;

                case 4:

                    int checkoutRoom = view.getRoomNo();

                    view.showMessage(
                            controller.checkOut(checkoutRoom));

                    break;

                case 5:

                    int deleteRoom = view.getRoomNo();

                    view.showMessage(
                            controller.deleteRoom(deleteRoom));

                    break;

                case 6:

                    System.out.println("Thank You!");
                    System.exit(0);

                default:

                    System.out.println("Invalid Choice");
            }
        }
    }
}