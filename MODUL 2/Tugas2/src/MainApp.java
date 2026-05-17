public class MainApp {
    public static void main(String[] args) {
        TaxiTicket ticket = new TaxiTicket("Alice", "Downtown", "Airport", 50.0, 30.0, 60.0);

        ticket.detailedInfo(); // Display full info
        ticket.checkStatus();           // Check taxi status
        ticket.displayRoute();           // Display route
        ticket.displayEstimatedDuration();          // Display estimated duration

        // Simulate slowing down and speeding up
        ticket.slowDown(20);
        ticket.speedUp(15);
    }
}
