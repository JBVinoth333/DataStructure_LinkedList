public class Customer {
    String name;
    String phoneNumber;
    LinkedLists<Message> sendMessages = new LinkedLists<>();
    LinkedLists<Message> receivedMessages = new LinkedLists<>();

    Customer(String name, String phoneNumber) {
        this.name = name;
        this.phoneNumber = phoneNumber;
    }

    public boolean removeSendMessage(Message m) {
        sendMessages.remove(sendMessages.indexOf(m));
        return true;
    }

    public boolean removeReceiveMessage(Message m) {
        receivedMessages.remove(receivedMessages.indexOf(m));
        return true;
    }

    public boolean clearSendMessages() {
        sendMessages.clear();
        return true;
    }

    public boolean clearReceiveMessages() {
        receivedMessages.clear();
        return true;
    }

    public String getMobileNumber() {
        return phoneNumber;
    }

    public String getName() {
        return name;
    }

    public String showSendMessage() {
        StringBuffer str = new StringBuffer();
        for (int i = 0; i < sendMessages.size(); i++) {
            int messageID = sendMessages.get(i).getMessageId();
            String receiverName = sendMessages.get(i).getReceiver().getName();
            String recevirNumber = sendMessages.get(i).getReceiver().getMobileNumber();
            String message = sendMessages.get(i).getMessage();
            str.append("Message ID: " + messageID + "\nName: " + receiverName + "\nMobile: " + recevirNumber
                    + "\nMessage: " + message + "\n\n");
        }

        return str.toString();

    }

    public String showReceivedMessag() {
        StringBuffer str = new StringBuffer();
        for (int i = 0; i < receivedMessages.size(); i++) {
            int messageID = receivedMessages.get(i).getMessageId();
            String senderName = receivedMessages.get(i).getSender().getName();
            String senderNumber = receivedMessages.get(i).getSender().getMobileNumber();
            String message = receivedMessages.get(i).getMessage();
            str.append("Message ID: " + messageID + "\nName: " + senderName + "\nMobile: " + senderNumber
                    + "\nMessage: " + message + "\n\n");
        }

        return str.toString();
    }
}