public class Message {
    static int idCreator;
    int messageID;
    String text;
    Customer sender;
    Customer receiver;

    Message(Customer sender, Customer receiver, String text) {
        this.sender = sender;
        this.receiver = receiver;
        this.text = text;
        messageID = idCreator++;
    }

    public String getMessage() {
        return text;
    }

    public Customer getSender() {
        return sender;
    }

    public Customer getReceiver() {
        return receiver;
    }

    public int getMessageId() {
        return messageID;
    }

}