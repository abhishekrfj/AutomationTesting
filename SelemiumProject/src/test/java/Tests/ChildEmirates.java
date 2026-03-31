package Tests;

public class ChildEmirates extends ParentAirCraft{
	public static void main(String[] args) {

		ChildEmirates cm=new ChildEmirates();
		cm.engines();
		cm.safetyGuidelines();
		cm.bodyColur();
		//class which is marked as abstract we can't create object of this
		//ParentAirCraft pc=new ParentAirCraft()-can't be done
		
	
		
	}

	@Override
	public void bodyColur() {
		
		System.out.println("Red colur on teh body");
	}

}
