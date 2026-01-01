package RideBookingSystem;

//Ride Started to Airport
//Ride Started to Mall
//Passenger 1 Fare: 100 | RideId: 101
//Passenger 2 Fare: 50 | RideId: 202

public class Main {
    public static void main(String[] args) {
        Passenger passenger1=new Passenger("pollavhi","Autoride");
        Passenger passenger2=new Passenger();
        passenger2.setDestination("vellore");
        passenger2.setRidetype("Cabride");


        if (passenger1.getRidetype()==("Autoride")){
            CabRide cab =  new CabRide("Z123",0);
            cab.startRide(passenger1.getDestination());

            passenger1.setRideId(cab.getRideId());
            passenger1.setFare(cab.getFare());
        }


        if (passenger2.getRidetype()==("Cabride")) {
            AutoRide auto = new AutoRide();
            auto.setRideId("x232");
            auto.setFare(0);
            auto.startRide(passenger2.getDestination());

            passenger2.setRideId(auto.getRideId());
            passenger2.setFare(auto.getFare());
        }
        System.out.println("Passenger 1 Fare: " + passenger1.getFare());
        System.out.println("ride id"+ passenger1.getRideId());

        System.out.println("Passenger 2 Fare: " + passenger2.getFare());
                System.out.println("ride id"+ passenger2.getRideId());

    }


    }


