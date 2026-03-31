package P1;
import java.util.Scanner;
class WatchedRecent{
	int top,size;
	String[] WR;
	WatchedRecent()
	{
		top=-1; size=50;
		WR=new String[size];
	}
	boolean IsEmpty()
	{
		if(top==-1)
			return true;
		else
			return false;
	}
	boolean IsFull()
	{
		if(top==size-1)
			return true;
		else 
			return false;
	}
	void push(String E)
	{
		WR[++top]=E;
	}
	String pop()
	{
		String E=WR[top];
	    WR[top--]=null;
	    return E;
	}
	String peek()
	{
		return WR[top];
	}
	boolean peep(String E)
	{
		boolean found=false;
		for(int i=0;i<=top;i++)
		{
			if(WR[i].equals(E))
			{
				found=true;
				break;
			}
		}
		return found;
	}
	void Display()
	{
		for(int i=top;i>=0;i--)
		{
			System.out.println("-->"+WR[i]);
		}
	}
}
