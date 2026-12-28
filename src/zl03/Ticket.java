package zl03;

public class Ticket {
    private int number;
    private String event;
    private double price;
    private static int totalTicketsCreated = 1;

    public Ticket(String event, double price) {
        this.number = totalTicketsCreated;
        this.event = event;
        this.price = price;
        totalTicketsCreated++;
    }

    public Ticket(Ticket other) {
        this.number = totalTicketsCreated++;
        this.event = other.event;
        this.price = other.price;
    }

    public Ticket(String event) {
        this(event, 50);
    }

    public void getInfo(){
        System.out.println("Bilet #" + this.number + ": " + this.event + ", Cena: " + this.price);
    }

    public static void getCreatedCount(){
        System.out.println("Ilość utworzonych biletów: " + (totalTicketsCreated -1));
    }
}
