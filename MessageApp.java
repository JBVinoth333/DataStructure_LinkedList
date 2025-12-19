
public class MessageApp {
	String appName;
	String companyName;
	LinkedLists<Customer> customers = new LinkedLists<>();

	MessageApp(String appName, String companyName) {
		this.appName = appName;
		this.companyName = companyName;
	}

	public static String displayMenu() {
		return "\n(LinkedList)\n1.Register Mobile Number\n2.Login\n3.Exit\n==============================";
	}

	public String showCustomerPage() {
		return "\n1.Send Message\n2.View Send Messages\n3.View Receive Message\n4.Delete\n5.Back\n==============================";
	}

	public String showDeleteOptions() {
		return "\n1.Delete Send Message\n2.Delete Receive Message\n3.Delete All Send Messages\n4.Delete All Receive Messages\n5.Back\n==============================";
	}

	public boolean sendMessage(String senderNum, String receiverNum, String message) {
		Customer sender = getCustomerByNumber(senderNum);
		Customer receiver = getCustomerByNumber(receiverNum);
		sender.sendMessages.add(new Message(sender, receiver, message));
		receiver.receivedMessages.add(new Message(sender, receiver, message));
		return true;
	}

	public Customer getCustomerByNumber(String mobileNUmber) {
		for (int i = 0; i < customers.size(); i++) {
			if (customers.get(i).getMobileNumber().equals(mobileNUmber)) {
				return customers.get(i);
			}
		}
		return null;
	}

	public String showSendMessage(String mobileNumber) {
		if (getCustomerByNumber(mobileNumber).sendMessages.size() == 0) {
			return "\nNo messages Available\n==============================";
		}
		return "\n" + getCustomerByNumber(mobileNumber).showSendMessage()
				+ "\n==============================";

	}

	public String showReceiveMessage(String mobileNumber) {
		if (getCustomerByNumber(mobileNumber).receivedMessages.size() == 0) {
			return "\nNo messages Available\n==============================";
		}
		return "\n" + getCustomerByNumber(mobileNumber).showReceivedMessag()
				+ "\n==============================";
	}

	public boolean addCustomer(Customer c) {
		customers.add(c);
		return true;
	}

	public boolean checkIsAlreadyExists(String mobileNum) {
		return customers.contains(getCustomerByNumber(mobileNum));

	}

}
