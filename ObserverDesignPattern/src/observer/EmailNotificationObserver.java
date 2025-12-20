package observer;

public class EmailNotificationObserver implements StockNotificationOberver {

	private final String userId;
	private final String email;
	
	public EmailNotificationObserver(String userId, String email) {
		this.userId=userId;
		this.email=email;
	}
	@Override
	public void update() {
		sendEmail();
	}

	private void sendEmail() {
		System.out.println("Email sent to the user : "+email);
	}
	@Override
	public String getNotification() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public String getUserId() {
		// TODO Auto-generated method stub
		return null;
	}
	 
}
