package learnJava;

public class AdvancedPaying {
	
	public static void main(String args[]) {
		
		AdvancedContext context= new AdvancedContext();
		
		context.setStrategy(new AdvancedUpi());
		
		context.Pay();
		
		context.setStrategy(new AdvancedCard());
		
		context.Pay();
		
	}
}
