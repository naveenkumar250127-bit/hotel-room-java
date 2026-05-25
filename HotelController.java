public class HotelController {

    Room[] rooms;
    int count;

    HotelController(int size) {
        rooms = new Room[size];
        count = 0;
    }

    void addRoom(int roomNo, String roomType) {
        rooms[count++] = new Room(roomNo, roomType);
    }

    Room[] getRooms() {
        return rooms;
    }

    int getCount() {
        return count;
    }

    Room searchRoom(int roomNo) {

        for (int i = 0; i < count; i++) {
            if (rooms[i].roomNo == roomNo) {
                return rooms[i];
            }
        }

        return null;
    }

    String bookRoom(int roomNo, String customerName) {

        Room room = searchRoom(roomNo);

        if (room == null)
            return "Room Not Found";

        if (!room.booked) {
            room.booked = true;
            room.customerName = customerName;
            return "Room Booked Successfully";
        }

        return "Room Already Booked";
    }

    String checkOut(int roomNo) {

        Room room = searchRoom(roomNo);

        if (room == null)
            return "Room Not Found";

        if (room.booked) {
            room.booked = false;
            room.customerName = "";
            return "Check-Out Successful";
        }

        return "Room is Already Empty";
    }

    String deleteRoom(int roomNo) {

        for (int i = 0; i < count; i++) {

            if (rooms[i].roomNo == roomNo) {

                for (int j = i; j < count - 1; j++) {
                    rooms[j] = rooms[j + 1];
                }

                rooms[count - 1] = null;
                count--;

                return "Room Deleted Successfully";
            }
        }

        return "Room Not Found";
    }
}