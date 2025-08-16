import java.util.*;

class Room {
    int roomNumber;
    String type; // Single, Double, Suite
    double price;
    boolean isBooked;
    String customerName;

    Room(int roomNumber, String type, double price) {
        this.roomNumber = roomNumber;
        this.type = type;
        this.price = price;
        this.isBooked = false;
        this.customerName = "";
    }

    void bookRoom(String customerName) {
        if (!isBooked) {
            this.isBooked = true;
            this.customerName = customerName;
            System.out.println("Room " + roomNumber + " booked successfully by " + customerName);
        } else {
            System.out.println("Room " + roomNumber + " is already booked.");
        }
    }

    void freeRoom() {
        if (isBooked) {
            System.out.println("Room " + roomNumber + " is now free. Previous customer: " + customerName);
            this.isBooked = false;
            this.customerName = "";
        } else {
            System.out.println("Room " + roomNumber + " is already free.");
        }
    }

    void showDetails() {
        System.out.println("Room " + roomNumber + " | Type: " + type + " | Price: " + price +
                " | Booked: " + (isBooked ? "Yes (by " + customerName + ")" : "No"));
    }
}

public class HotelManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Sample rooms
        Room[] rooms = {
                new Room(101, "Single", 1000),
                new Room(102, "Double", 2000),
                new Room(103, "Suite", 5000)
        };

        while (true) {
            System.out.println("\n--- Hotel Management System ---");
            System.out.println("1. View Rooms");
            System.out.println("2. Book Room");
            System.out.println("3. Free Room");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("\n--- Room Details ---");
                    for (Room r : rooms) {
                        r.showDetails();
                    }
                    break;

                case 2:
                    System.out.print("Enter room number to book: ");
                    int rno = sc.nextInt();
                    sc.nextLine(); // consume newline
                    System.out.print("Enter customer name: ");
                    String name = sc.nextLine();
                    boolean found = false;
                    for (Room r : rooms) {
                        if (r.roomNumber == rno) {
                            r.bookRoom(name);
                            found = true;
                            break;
                        }
                    }
                    if (!found) System.out.println("Invalid room number!");
                    break;

                case 3:
                    System.out.print("Enter room number to free: ");
                    int rnum = sc.nextInt();
                    boolean freed = false;
                    for (Room r : rooms) {
                        if (r.roomNumber == rnum) {
                            r.freeRoom();
                            freed = true;
                            break;
                        }
                    }
                    if (!freed) System.out.println("Invalid room number!");
                    break;

                case 4:
                    System.out.println("Exiting... Thank you!");
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
