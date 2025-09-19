package user;
import java.io.Serializable;
import ticket.Ticket;
public class User implements Serializable
{
	private int userId;
	private String name;
	private int age;
	private String gender;
	private long mNumber;
	
	private Ticket t;
	public User()
	{
		
	}
	public User(int userId, String name, int age, String gender, long mNumber,Ticket t)
	{
		this.userId = userId;
		this.name = name;
		this.age = age;
		this.gender = gender;
		this.mNumber = mNumber;
		this.t=t;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	public String getGender() {
		return gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}
	public long getmNumber() {
		return mNumber;
	}
	public void setmNumber(long mNumber) {
		this.mNumber = mNumber;
	}
	public int getUserId() {
		return userId;
	}
	  public Ticket getTicket() {
	        return t;
	    }
	public void userDetails()
	{
		System.out.println("UserId: "+getUserId());
		System.out.println("UserName: "+getName());
		System.out.println("Age: "+getAge());
		System.out.println("Gender: "+getGender() );
		System.out.println("MobileNumber: "+getmNumber());
		 if (t != null) 
		 {
	         t.ticketDetails();
	     } 
	}
	@Override
	public String toString() {
		return "UserId" + userId + "\n name=" + name + "\n age=" + age + "\n gender=" + gender + "\n mNumber="
				+ mNumber + "\n ";
	}
	
	
	
	
	
}
