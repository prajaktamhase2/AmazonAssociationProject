package main;

import services.BlueDart;
import services.DeliveryServices;
import services.FedEx;
import services.FirstFlight;



public class LaunchAmazon {
	public static void main(String[] args) {
		//constructor injection
		Amazon amz=new Amazon(new FirstFlight());
		
//		FedEx fedEx=new FedEx();
//		
//		amz.setService(fedEx);
		
		//amz.setService(fedEx);
		
		// Setter injection 
//		amz.setService(new FedEx());
//		amz.setService(new BlueDart());
//		
		Boolean status=amz.deliveryProduct(4545.4);
		if(status)
			System.out.println("Product Delivery Sucessfull");
		else
			System.out.println("Failed to Deliver Product");
	}

	private static void Product(int i, int j) {
		// TODO Auto-generated method stub
		
	}

}
            
// INJECTING DEPENDENT OBJECT/DEPENDENCY INTO TARGET CLASS IS CALLED AS DEPENDENCY INJECTION
// IF THIS IS DONE THROUGH SETTER WE CALL AS SETTER INJECTION
// IF THIS IS DONE THROUGH CONSTRUCTOR ITS CALLED AS CONSTRUCTOR INJECTION
// TARGET CLASS/OBJECT==>A CLASS WHOSE SERVICES OF OTHER CLASSES ARE BEING USED 
//EG IN THIS PROJECT ==>AMAZON CLASS
//DEPENDENT OBJECT/CLASS ==> A CLASS WHOSE SERVICES WILL BE USED IN TARGET CLASS
// EG IN THIS PROJECT ==> FIRSTFLIGHT,FEDEX,BLUEDART
  