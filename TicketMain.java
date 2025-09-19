package ticketMain;
import java.util.Scanner;
import ticket.Ticket;
import ticket_booking_system.TicketBookingSystem;
import user.User;
public class TicketMain 
{
	public static void main(String[] args) 
	{
		Scanner scan=new Scanner(System.in);
		TicketBookingSystem t=new TicketBookingSystem();
		boolean start =true;
		while(start)
		{
		
		System.out.println("Enter the choices: ");
		System.out.println("Enter 1 to add user: ");
		System.out.println("Enter 2 to show user: ");
		System.out.println("Enter 3 to show ticket: ");
		System.out.println("Enter 4 to book ticket: ");
		System.out.println("Enter 5 to change boardingPoint: ");
		System.out.println("Enter 6 to change destinationPoint: ");
		System.out.println("Enter 7 to cancelTicket: ");
		System.out.println("Enter 8 to remove user: ");
		System.out.println("Enter 9 to exit");
		int choice=scan.nextInt();
		
			switch(choice)
			{
			case 1:
			{
				System.out.println("Enter userId: ");
				int userId=scan.nextInt();
				System.out.println("Enter user name: ");
				String name=scan.next();
				System.out.println("Enter the age: ");
				int age=scan.nextInt();
				System.out.println("Enter the user Gender: ");
				String gender=scan.next();
				System.out.println("Enter the mobile number: ");
				long mNumber=scan.nextLong();	
				System.out.println();
				t.addUser(new User(userId, name, age, gender, mNumber, null));
			}
			break;
			case 2:
			{
				System.out.println("enter the user id to show ticket");
				int userId=scan.nextInt();
				t.showUsers(userId);
				System.out.println();
			}
			break;
			case 3:
			{
				System.out.println("enter the user id to show ticket");
				int userId=scan.nextInt();
				System.out.println("enter the ticket id");
				int TicketId=scan.nextInt();
			     t.showTickets(userId,TicketId);
			     System.out.println();
			}
			break;
			case 4:
			{
				System.out.println("Enter the userId to book ticket");
				int userId=scan.nextInt();
				System.out.println("Enter the ticketCost");
				int ticketCost=scan.nextInt();
				System.out.println("Enter the Boarding Point");
				String boardingPoint=scan.next();
				System.out.println("Enter the destination point");
				String destinationPoint=scan.next();
				System.out.println("Enter the seatNumber");
				int seatNo=scan.nextInt();
				Ticket ticket = new Ticket(ticketCost, boardingPoint, destinationPoint, seatNo);
                t.bookTicket(userId, ticket);
                System.out.println();
			}
			break;
			case 5:
			{
				System.out.println("Enter userId: ");
				int userId=scan.nextInt();
				System.out.println("Enter the ticket id");
				int ticketId=scan.nextInt();
				System.out.println("Enter the new boardingPoint");
				String boardingPoint=scan.next();
				t.chBPt(userId,ticketId,boardingPoint);
				System.out.println();
			}
			break;

			case 6:
			{
				System.out.println("Enter userId: ");
				int userId=scan.nextInt();
				System.out.println("Enter the ticket id");
				int ticketId=scan.nextInt();
				System.out.println("Enter the new destination point");
				String destinationPoint=scan.next();
				t.chDPt(userId,ticketId,destinationPoint);
				System.out.println();
			}
			break;

			case 7:
			{
				System.out.println("Enter userId: ");
				int userId=scan.nextInt();
				System.out.println("Enter the ticket id");
				int ticketId=scan.nextInt();
				t.cancelTicket(userId,ticketId);
				System.out.println();
			}
			break;

			case 8:
			{	
				System.out.println("Enter userId: ");
				int userId=scan.nextInt();
				t.removeUser(userId);
				System.out.println();
			}
			break;

			case 9:
			{
				 start = false;
                 System.out.println("Thank You....");
                 System.out.println();
			}
			break;
			default:
            {
                System.out.println("Invalid choice! Please try again.");
            }
		
	}
}
}
}
