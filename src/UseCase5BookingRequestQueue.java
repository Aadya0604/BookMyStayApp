public class UseCase5BookingRequestQueue {

    public static void main(String[] args) {

        System.out.println("=======================================");
        System.out.println("   Book My Stay Application ");
        System.out.println("=======================================");
        System.out.println("Version: 5.0\n");

        BookingRequestQueue bookingQueue = new BookingRequestQueue();

        // Add booking requests
        bookingQueue.addRequest(new Reservation("Aadya", "Single Room"));
        bookingQueue.addRequest(new Reservation("Rohan", "Double Room"));
        bookingQueue.addRequest(new Reservation("Neha", "Suite Room"));

        // Display queue
        bookingQueue.displayRequests();
    }
}