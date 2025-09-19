package ticket;
import java.io.Serializable;
import java.util.Random;

public class Ticket implements Serializable {
    private int ticketId;
    private int ticketCost;
    private String boardingPoint;
    private String destinationPoint;
    private int seatNo;

    Random r = new Random(); // to generate random id

    public Ticket() {
    }

    public Ticket(int ticketCost, String boardingPoint, String destinationPoint, int seatNo) {
        this.ticketId = r.nextInt(1234567);
        this.ticketCost = ticketCost;
        this.boardingPoint = boardingPoint;
        this.destinationPoint = destinationPoint;
        this.seatNo = seatNo;
    }

    public int getTicketId() {
        return ticketId;
    }
    public int getTicketCost() {
        return ticketCost;
    }

    public void setTicketCost(int ticketCost) {
        this.ticketCost = ticketCost;
    }

    public String getBoardingPoint() {
        return boardingPoint;
    }

    public void setBoardingPoint(String boardingPoint) {
        this.boardingPoint = boardingPoint;
    }

    public String getDestinationPoint() {
        return destinationPoint;
    }

    public void setDestinationPoint(String destinationPoint) {
        this.destinationPoint = destinationPoint;
    }

    public int getSeatNo() {
        return seatNo;
    }

    public void setSeatNo(int seatNo) {
        this.seatNo = seatNo;
    }

    public void ticketDetails() {
        System.out.println("TicketId: " + getTicketId());
        System.out.println("TicketCost: " + getTicketCost());
        System.out.println("BoardingPoint: " + getBoardingPoint());
        System.out.println("Destination: " + getDestinationPoint());
        System.out.println("SeatNumber: " + getSeatNo());
    }

    @Override
    public String toString() {
        return "TicketId=" + ticketId + "\n ticketCost=" + ticketCost + "\n boardingPoint=" + boardingPoint
                + "\n destinationPoint=" + destinationPoint + "\n seatNo=" + seatNo + "\n";
    }
}
