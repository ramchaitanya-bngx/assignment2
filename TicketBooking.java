import java.util.HashMap;
import java.util.Map;

public class TicketBooking {

    private static final String INVALID_INPUT_MESSAGE = "Invalid input!";
    private static final String BOOKING_SUCCESS_MESSAGE = "Tickets booked for ";
    private static final String NOT_ENOUGH_TICKETS_MESSAGE = "Not enough tickets available!";

    private final Map<String, Map<String, Integer>> movieSchedule = new HashMap<>();

    public TicketBooking() {
        initializeSchedule();
    }

    private void initializeSchedule() {
        Map<String, Integer> movieATimeSlots = new HashMap<>();
        movieATimeSlots.put("10:00 AM", 5);
        movieSchedule.put("MovieA", movieATimeSlots);

        Map<String, Integer> movieBTimeSlots = new HashMap<>();
        movieBTimeSlots.put("1:00 PM", 3);
        movieSchedule.put("MovieB", movieBTimeSlots);
    }

    public void bookTicket(final String movieName, final String timeSlot, final int tickets) {

        if (!isValidInput(movieName, timeSlot, tickets)) {
            System.out.println(INVALID_INPUT_MESSAGE);
            return;
        }

        if (isAvailable(movieName, timeSlot, tickets)) {
            updateAvailability(movieName, timeSlot, tickets);
            System.out.println(BOOKING_SUCCESS_MESSAGE + movieName + " at " + timeSlot);
        } else {
            System.out.println(NOT_ENOUGH_TICKETS_MESSAGE);
        }
    }

    private boolean isValidInput(
            final String movieName,
            final String timeSlot,
            final int tickets) {

        return movieName != null && timeSlot != null && tickets > 0;
    }

    private boolean isAvailable(
            final String movieName,
            final String timeSlot,
            final int tickets) {

        Map<String, Integer> timeSlots = movieSchedule.get(movieName);
        return timeSlots != null
                && timeSlots.containsKey(timeSlot)
                && timeSlots.get(timeSlot) >= tickets;
    }

    private void updateAvailability(
            final String movieName,
            final String timeSlot,
            final int tickets) {

        Map<String, Integer> timeSlots = movieSchedule.get(movieName);
        int remainingTickets = timeSlots.get(timeSlot) - tickets;
        timeSlots.put(timeSlot, remainingTickets);
    }
}
