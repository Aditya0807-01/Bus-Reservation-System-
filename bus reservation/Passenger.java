
public class Passenger {

    private String passengerId;
    private String name;
    private String busNo;
    private String status;

    public Passenger(String passengerId,
                     String name,
                     String busNo,
                     String status) {

        this.passengerId = passengerId;
        this.name = name;
        this.busNo = busNo;
        this.status = status;
    }

    public String getPassengerId() {
        return passengerId;
    }

    public String getName() {
        return name;
    }

    public String getBusNo() {
        return busNo;
    }

    public String getStatus() {
        return status;
    }

    @Override
    public String toString() {

        return "Passenger ID: " + passengerId +
                " | Name: " + name +
                " | Bus: " + busNo +
                " | Status: " + status;
    }
}