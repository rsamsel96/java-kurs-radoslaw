package zl03;

public class TicketApp {
    public static void main(String[] args) {

        Ticket[] tickets = new Ticket[10];
        tickets[0] = new Ticket("Koncert", 100);
        tickets[1] = new Ticket("Kabaret", 80);
        tickets[2] = new Ticket("Cyrk", 110);
        tickets[3] = new Ticket(tickets[0]);
        tickets[4] = new Ticket(tickets[1]);

        System.out.println("Oryginał: ");
        tickets[0].getInfo();
        System.out.println("Kopia: ");
        tickets[3].getInfo();

        System.out.println("Wszystkie bilety: ");
        for (Ticket ticket : tickets) {
            if (ticket != null) {
                ticket.getInfo();
            }
        }

        Ticket.getCreatedCount();

    }
}
