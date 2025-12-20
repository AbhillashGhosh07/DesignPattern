package observable;

import java.util.*;
import observer.StockNotificationOberver;

public class IphoneProductObservable implements StockAvailabilityObservable {

	private final String productId;
	private final String productName;
	private final double price;
	private int stockQuantity;
	private final List<StockNotificationOberver> observers;
	
	public IphoneProductObservable(String productId, String productName, double price, int stockQuantity) {
		this.productId=productId;
		this.productName=productName;
		this.price = price;
		this.stockQuantity=stockQuantity;
		this.observers=new ArrayList<>();	
	}
	
	
	@Override
	public void addStockObserver(StockNotificationOberver observer) {
		observers.add(observer);
		System.out.println();
	}

	@Override
	public void removeStockObserver(StockNotificationOberver observer) {
		observers.remove(observer);
		System.out.println();

	}

	@Override
	public boolean purchase(int quantity) {
		if(stockQuantity>=quantity) {
			stockQuantity-=quantity;
			System.out.println("Purchase Successful for : "+productName);
			return true;
		}
		else {
			System.out.println("Product is currently out of stock");
			return false;
		}
	}

	@Override
	public void restock(int qty) {
		boolean wasOutOfStock=(stockQuantity==0);
		stockQuantity+=qty;
		
		System.out.println("Item restocked : "+stockQuantity);
		if(wasOutOfStock && stockQuantity>0)
			notifyObservers();
		
	}


	private void notifyObservers() {
		if(stockQuantity>0 && !observers.isEmpty())
			System.out.println("Notifying "+observers.size()+ " subscribers");
		
		List<StockNotificationOberver> observerToNotify=new ArrayList<>(observers);
		for(StockNotificationOberver obs:observerToNotify)
			obs.update();
	}

}
