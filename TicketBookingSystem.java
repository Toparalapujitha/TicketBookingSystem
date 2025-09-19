package ticket_booking_system;
import java.util.ArrayList;
import java.util.Iterator;
import ticket.Ticket;
import user.User;
public class TicketBookingSystem {
ArrayList <User> user=new ArrayList<User>();
ArrayList <Ticket> ticket= new ArrayList<Ticket>();
	//Add User
public void addUser(User u)
{
	user.add(u);
	System.out.println(u.getName()+" User is added successfully");
}
		//GetUserById
public User getUserById(int userId)
{
	if(user.isEmpty())
	{
		System.out.println("no users are added..");
	}
	else
	{
		for(User u:user)
		{
			if(u.getUserId()==userId)
			{
				return u;
			}
		}
	}
	return null;
}
		//GetTicketby Id
public Ticket getTicketId(int ticketId)
{
	
	if(ticket.isEmpty())
	{
		System.out.println("No tickets are booked..");
	}
	else
	{
		for(Ticket t:ticket)
		{
			if(t.getTicketId()==ticketId)
			{
				return t;
			}
		}
	}
	return null;
}

		//Book Ticket
public void bookTicket(int userId,Ticket t)
{
	User u=getUserById(userId);
	if(u.getUserId()==userId)
	{
		ticket.add(t);
		System.out.println(u.getName()+" booked tickets successfully..");
		System.out.println(t.getTicketId()+" Ticket Id");
	}
	else
	{
		System.out.println("Invalid userId");
	}	
}
		//Show Ticket
public void showTickets(int userId,int TicketId)
{
	if(ticket.isEmpty())
	{
		System.out.println("No User Added");
	}
	else
	{
		User u=getUserById(userId);
		if(u.getUserId()==userId)
		{
			Ticket t=getTicketId(TicketId);
			 if(t.getTicketId()==TicketId)
			t.ticketDetails();
		}
	}
	
}
		//Show User
public void showUsers(int userId)
{
	if(user.isEmpty())
	{
		System.out.println("No User Added");
	}
	else
	{
		User u=getUserById(userId);
		if(u.getUserId()==userId)
		
			u.userDetails();
		
	}
}
		//Change Boarding Point
public void chBPt(int userId,int ticketId,String newBordingPoint)
{
	if(user.isEmpty())
	{
		System.out.println("No user is added");
	}
	else
	{			
			User u=getUserById(userId);
			if(u.getUserId()==userId)
			{
				if(ticket.isEmpty())
				{
					System.out.println("no ticket is booked");
				}
				else
				{
				Ticket t=getTicketId(ticketId);
				if(t.getTicketId()==ticketId)
				{
					t.setBoardingPoint(newBordingPoint);
					System.out.println("Boarding point chance successfully");
				}
				else
				{
					System.out.println("invalid ticketid");
				}
			}	
		}
			else
			{
				System.out.println("Invalid userid");
			}
	}	
}
		//Change DestinationPoint
public void chDPt(int userId,int ticketId,String newDestinationPoint)
{
	if(user.isEmpty())
	{
		System.out.println("No user is added");
	}
	else
	{
			User u=getUserById(userId);
			if(u.getUserId()==userId)
			{
				if(ticket.isEmpty())
				{
					System.out.println("no ticket is booked");
				}
				else
				{
				Ticket t=getTicketId(ticketId);
				if(t.getTicketId()==ticketId)
				{
					t.setDestinationPoint(newDestinationPoint);
					System.out.println("Destination point changed successfully");
				}
				else
				{
					System.out.println("invalid ticketid");
				}
			}

		}
			else
			{
				System.out.println("Invalid userid");
			}
	}
	}	

		//CancelTicket
public void cancelTicket(int userId,int ticketId)
{
	if(user.isEmpty())
	{
		System.out.println("No user is added yet");
	}
	else
	{
		User u=getUserById(userId);
		if(u.getUserId()==userId)
		{
			if(ticket.isEmpty())
			{
				System.out.println("Ticket not yet booked..");
			}
			else
			{
				
				Ticket t=getTicketId(ticketId);
				Iterator <Ticket> itr=ticket.iterator();
				while(itr.hasNext())
				{
					Ticket t1=itr.next();
					if(t.getTicketId()==ticketId)
					{
						itr.remove();
						System.out.println("Ticket cancelled succesfully: "+u.getUserId());
					}
					else
					{
						System.out.println("Invalid ticketId");
					}
				}	
			}
		}
		
		else
		{
			System.out.println("Invalid userId");
		}	
	}
}
		//Remove user
public void removeUser(int userId)
{
	if(user.isEmpty())
	{
		System.out.println("No user is added yet");
	}
	else
	{
		User u=getUserById(userId);
		if(u.getUserId()==userId)
		{
			Iterator <User> itr=user.iterator();
			while(itr.hasNext())
			{
				User u1=itr.next();
				itr.remove();
				System.out.println("User removed successfully "+u.getUserId());
			}	
		}
		else
		{
			System.out.println("Invalid userId ");
		}
	}
}

}
