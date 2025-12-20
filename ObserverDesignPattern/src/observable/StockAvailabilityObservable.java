package observable;

import observer.StockNotificationOberver;

public interface StockAvailabilityObservable {
	
	void addStockObserver(StockNotificationOberver observer);
	
	void removeStockObserver(StockNotificationOberver observer);
	
	boolean purchase(int quantity);
	
	void restock(int quantity);

}
