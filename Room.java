class Room {

    int roomNo;
    String roomType;
    boolean booked;
    String customerName;

    Room(int roomNo, String roomType) {
        this.roomNo = roomNo;
        this.roomType = roomType;
        this.booked = false;
        this.customerName = "";
    }
}