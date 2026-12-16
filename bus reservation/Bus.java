public class Bus {

    private String busNo;
    private String source;
    private String destination;
    private String departureTime;
    private double fare;
    private int seatsAvailable;

    public Bus(String busNo, String source,
               String destination, String departureTime,
               double fare, int seatsAvailable) {

        this.busNo = busNo;
        this.source = source;
        this.destination = destination;
        this.departureTime = departureTime;
        this.fare = fare;
        this.seatsAvailable = seatsAvailable;
    }

    public String getBusNo() {
        return busNo;
    }

    public String getSource() {
        return source;
    }

    public String getDestination() {
        return destination;
    }

    public String getDepartureTime() {
        return departureTime;
    }

    public double getFare() {
        return fare;
    }

    public int getSeatsAvailable() {
        return seatsAvailable;
    }

    public void setSeatsAvailable(int seatsAvailable) {
        this.seatsAvailable = seatsAvailable;
    }

    @Override
    public String toString() {

        return "Bus No: " + busNo +
                " | Route: " + source + " to " + destination +
                " | Time: " + departureTime +
                " | Fare: Rs. " + fare +
                " | Available Seats: " + seatsAvailable;
    }
}