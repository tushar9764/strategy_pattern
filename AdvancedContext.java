package learnJava;

public class AdvancedContext {

	AdvancedPay paymethod;
	
	void setStrategy(AdvancedPay paymethod){
		this.paymethod=paymethod;
	}
	
	void Pay() {
		paymethod.Pay();
	}
}
