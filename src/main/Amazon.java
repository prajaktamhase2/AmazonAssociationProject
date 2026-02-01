package main;

import services.DeliveryServices;
import services.FedEx;
import services.FirstFlight;

public class Amazon {
	
	private DeliveryServices service;
	
	public Amazon(FirstFlight firstFlight) {
		// TODO Auto-generated constructor stub
	}






	public void setService(DeliveryServices service) {
		this.service = service;
	}






	public Boolean deliveryProduct1(double amount) {
		//FedEx fed=new FedEx();
		return service.deliveryProduct(amount);
				
	}






	public void setService(FedEx service2) {
		// TODO Auto-generated method stub
		
	}






	public Boolean deliveryProduct(double amount) {
		// TODO Auto-generated method stub
		return null;
	}

}
