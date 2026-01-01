package RideBookingSystem;

public class Passenger {
    private String destination;
    private String ridetype;
    private String rideId;
    private int fare;
    private CabRide cabRide;
    private AutoRide autoRide;

  public Passenger(String destination,String ridetype){
      this.destination=destination;
      this.ridetype=ridetype;

  }

  public Passenger(){


  }

    public String getDestination() {
        return destination;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public String getRidetype() {
        return ridetype;
    }

    public void setRidetype(String ridetype) {
        this.ridetype = ridetype;
    }

    public String getRideId() {
        return rideId;
    }

    public void setRideId(String rideId) {
        this.rideId = rideId;
    }

    public int getFare() {
        return fare;
    }

    public void setFare(int fare) {
        this.fare = fare;
    }
}
