
public class Flight {
    //Assigning array of Passenger objects to represent seats
 private Passenger[] seats ;
    //Constructor to initialize the seats array
    public Flight (int seatCount){
        //Initializing the seats array with the given seat count
    seats = new Passenger[seatCount];
    }
    //Main method for testing purposes
    public static void main (String[] args) {}
    //Method to insert a passenger into the flight
    public void insertPassenger(String name, int age) {
        //Iterating through the seats array to find an empty seat
        for (int i = 0; i < seats.length; i++) {
            //Checking if the seat is empty
            if(seats[i] == null) {
                //Creating a new Passenger object and assigning it to the empty seat
                seats[i] = new Passenger(name, age);
                System.out.println("Passenger " + name + " added to seat " + i);
                return; //Exit after adding the passenger
            }
        }
        //If we get here, no empty seats were found
        System.out.println("No available seats for passenger " + name);
    }//
      public void showSeating() {
        //
        for (int i = 0; i < seats.length; i++) {
            System.out.print("Seat " + (i + 1) + ": ");
            if (seats[i] == null) {
                System.out.println("Empty");
            } else {
                System.out.println(seats[i].getName() + " (Age " + seats[i].getAge() + ")");
            
            }
        }
    }
    public void removePassenger(int seatNumber){
        //change the seat number to corresponding index 
        int index = seatNumber - 1;
            //Setting up a message for a choice of seat outside the perimiter
            if (index < 0 || index >= seats.length) {
                System.out.println("Invalid seat number.");
                return;
            }
            //If the seat is already empty(null), this message is shown
            if (seats[index] == null) {
                System.out.println("Seat " + seatNumber + " is already empty.");
            }
            //If the seat is occupied this message is shown  
            else {
                System.out.println("Removing passenger " + seats[index].getName() + " from seat " + seatNumber);
                // This line is what actually removes the passenger, it makes the seat index null(empty)
                seats[index] = null;
        }    
    }
            public void switchSeats(int seatNumber1, int seatNumber2) {
        int index1 = seatNumber1 - 1;
        int index2 = seatNumber2 - 1;   
        if (index1 < 0 || index1 >= seats.length || index2 < 0 || index2 >= seats.length) {
            System.out.println("Invalid seat number(s).");
            return;           
}
        Passenger temp = seats[index1];
        seats[index1] = seats[index2];
        seats[index2] = temp;
        System.out.println("Switched passengers between seat " + seatNumber1 + " and seat " + seatNumber2);
    }
        public void reNamePassenger(int seatNumber, String newName) {
        int index = seatNumber - 1;
        if (index < 0 || index >= seats.length) {
            System.out.println("Invalid seat number.");
            return; 
        }        
        if (seats[index] == null) {
            System.out.println("Seat " + seatNumber + " is empty. Cannot rename passenger.");
            return;
        }
        seats[index].setName(newName);
        System.out.println("Passenger in seat " + seatNumber + " renamed to " + newName);
    }
        public int countPassengers(){
        int countPassengers = 0;
        for (int i = 0; i < seats.length; i++) {
            if (seats[i] != null) {
                countPassengers++;
            }
        }
        return countPassengers;
    }
}

       

    

    