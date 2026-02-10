import java.util.*;

class MovieTicket {

    String movieName;
    int tickets;
    int seat;
    double price;
    double totalAmount;

    MovieTicket(String movieName) {
        this.movieName = movieName;
        this.tickets = 1;
        this.price = 150;
        this.seat=50;
        totalAmount = tickets * price;
    }

    MovieTicket(String movieName, int tickets) {
        this.movieName = movieName;
        this.tickets = tickets;
        this.price = 150;
        this.seat=50;
        totalAmount = tickets * price;
    }

    MovieTicket(String movieName, int tickets, double price) {
        this.movieName = movieName;
        this.tickets = tickets;
        this.price = price;
        this.seat=50;
        totalAmount = tickets * price;
    }

    void display() {
        System.out.println("Movie Name : " + movieName);
        System.out.println("Tickets    : " + tickets);
        System.out.println("Price      : " + price);
        System.out.println("Total Amt  : " + totalAmount);
        System.out.println("Available Seats: "+(seat-tickets));
        System.out.println("------------------");
        
    }
}

public class Main {
    public static void main(String[] args) {

        MovieTicket booking1 = new MovieTicket("Leo");
        MovieTicket booking2 = new MovieTicket("Jailer", 3);
        MovieTicket booking3 = new MovieTicket("Vikram", 2, 200);

        booking1.display();
        booking2.display();
        booking3.display();
    }
}