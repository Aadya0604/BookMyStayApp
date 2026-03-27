import java.util.LinkedList;
import java.util.Queue;

class BookingRequestQueue {

    private Queue<Reservation> queue;

    public BookingRequestQueue() {
        queue = new LinkedList<>();
    }

    // Add request
    public void addRequest(Reservation r) {
        queue.add(r);
        System.out.println("Request added for " + r.guestName);
    }

    // Display all requests
    public void displayRequests() {
        System.out.println("\nBooking Requests Queue:");

        for (Reservation r : queue) {
            r.display();
        }
    }
}