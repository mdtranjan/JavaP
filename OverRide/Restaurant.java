package OverRide;

class DineIn
{
	 void TakeAway()
	{
		System.out.println("Your Order is Ready");
	}
	
	}

public class Restaurant extends DineIn
{
     void TakeAway()
    {
    	System.out.println("Please wait");
    	super.TakeAway();
    }	
    public static void main(String[] args) {
		Restaurant r = new Restaurant();
		
		r.TakeAway();
	}
}
