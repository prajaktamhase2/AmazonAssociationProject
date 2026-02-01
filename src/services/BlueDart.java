package services;

public class BlueDart implements DeliveryServices {

	@Override
	public Boolean deliveryProduct(double amount) {
		System.out.println("Product delivered through BlueDart and amount paid is " + amount);		
				return true;
	}

}
