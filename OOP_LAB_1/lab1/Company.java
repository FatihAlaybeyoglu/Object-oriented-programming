package lab1;

public class Company {
    private String companyName;
    private Tour[] tours;
    private Ticket[] tickets;
    private Staff[] staffs;
    private int currentTour = 0;
    private int currentTicket = 0;
    private int currentStaff = 0;

    public Company(String companyName, int tourCount,int ticketCount,int staffCount) {
        this.companyName = companyName;
        this.tours = new Tour[tourCount];
        this.tickets = new Ticket[ticketCount];
        this.staffs = new Staff[staffCount];
    }

    public void addTour(Tour tour) {
        if(currentTour == tours.length) {
            System.out.println("The company already fulled");
        }
        else{
            tours[currentTour] = tour;
            currentTour++;
        }
    }

    public void addTicket(Ticket ticket) {
        if(currentTicket == tickets.length) {
            System.out.println("The company already fulled");
        }
        else{
            tickets[currentTicket] = ticket;
            currentTicket++;
        }
    }

    public void listTours() {
        for(int i = 0; i < currentTour; i++) {
            System.out.println("Tour: "+ tours[i].getTourName() + " | " + "City: " + tours[i].getCity()+ " | " + "Price: " + tours[i].getPrice() + "$");
        }
    }

    public void listTickets() {
        for(int i = 0; i < currentTicket; i++) {
            System.out.println("From: " + tickets[i].getDeparture() + " | " + "To: " + tickets[i].getArrival() +  " | " + "Airline: " + tickets[i].getAirlineCompany() +  " | " + "Price: " + tickets[i].getPrice()+ "$");
        }
    }

    public void searchTour(String tourCity) {
        System.out.println("Tours Found in " + tourCity + ":");
        for(int i = 0; i < currentTour; i++) {
            if(tours[i].getCity().equals(tourCity)) {
                System.out.println("Tour Name: " + tours[i].getTourName() + " | " + "Price: " + tours[i].getPrice());
            }
        }
    }

    public void searchCheapestTicket(String cityName) {
        double min = Integer.MAX_VALUE;
        Ticket cheapestTicket = null;
        for(int i = 0; i < currentTicket; i++) {
            if(tickets[i].getArrival().equals(cityName)) {
                if(min > tickets[i].getPrice()) {
                    cheapestTicket = tickets[i];
                    min = tickets[i].getPrice();
                }
            }
        }
        if(cheapestTicket != null)
        System.out.println("Cheapest ticket to " + cityName + " is" + " " + min + "$ from " + cheapestTicket.getAirlineCompany());
        else{
            System.out.println("There is no ticket to" + cityName);
        }
    }

    public void showCitiesWithToursAndFlights() {
        int tourCount2 = 0;
        int ticketCount2 = 0;
        int cityCount2 = 0;
        String[] tourCity2 = new String[currentTour];
        String[] ticketCity2 = new String[currentTicket];
        String[] cities = new String[currentTour * currentTicket];
        for(int i = 0; i < currentTour; i++) {
            int found = 0;
            int j = 0;
            while(j < tourCount2 && found != 1) {
                if(tours[i].getCity().equals(tourCity2[j])) {
                    found = 1;
                }
                    j++;
            }
            if(found != 1){
                tourCity2[tourCount2++] = tours[i].getCity();
            }
        }
        for(int i = 0; i < currentTicket; i++) {
            int found = 0;
            int j = 0;
            while(j < ticketCount2 && found != 1) {
                if(tickets[i].getArrival().equals(ticketCity2[j])) {
                    found = 1;
                }
                else{
                    j++;
                }
            }
            if(found != 1){
                ticketCity2[ticketCount2++] = tickets[i].getArrival();
            }
        }

        for(int i = 0; i < tourCount2; i++) {
            int found = -1;
            int j = 0;
            while (j < ticketCount2 && found == -1) {
                if (tourCity2[i].equals(ticketCity2[j])) {
                    found = j;
                }
                if (found != -1) {
                    cities[cityCount2++] = ticketCity2[found];
                }
                j++;
            }
        }
        System.out.println("Cities that have both a tour and a flight available:  ");
        for(int i = 0; i < cityCount2; i++) {
            System.out.println("- "+ cities[i]);
        }


        

    }

    public void addStaff(Staff staff) {
        if(currentStaff == staffs.length) {
            System.out.println("The company already fulled");
        }
        else{
            staffs[currentStaff] = staff;
            currentStaff++;
        }
    }

    public double averageStaffSalary() {
        double count = 0;
        double sum = 0;
        for(Staff staff : staffs) {
            if(staff != null && staff.getSalary() > 0) {
                sum += staff.getSalary();
                count++;
            }
        }
        if(count == 0) {
            return 0;
        }
        return sum/count;
    }

    public int findOldestStaffAge() {
        int maxAge = -1;
        for(Staff staff : staffs) {
            if(staff != null && staff.getAge() > maxAge) {
                maxAge = staff.getAge();
            }
        }
        return maxAge;
    }
}
