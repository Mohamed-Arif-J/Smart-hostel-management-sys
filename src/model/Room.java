package model;

public class Room {
    private int roomId;
    private String roomNumber;
    private int capacity;
    private int occupied;

    public Room(int roomId, String roomNumber, int capacity, int occupied) {
        this.roomId = roomId;
        this.roomNumber = roomNumber;
        this.capacity = capacity;
        this.occupied = occupied;
    }

    public int getRoomId() {
        return roomId;
    }

    public String getRoomNumber() {
        return roomNumber;
    }

    public int getCapacity() {
        return capacity;
    }

    public int getOccupied() {
        return occupied;
    }

    public int getAvailableSeats() {
        return capacity - occupied;
    }
}