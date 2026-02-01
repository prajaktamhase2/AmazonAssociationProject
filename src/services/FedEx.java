package services;

public class FedEx implements DeliveryServices {

	public Boolean deliveryProduct(double amount) {
		System.out.println("Product delivered through FedEx and amount paid is " + amount);		
		return true;
	}

}
