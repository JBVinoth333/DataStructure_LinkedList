
import java.util.InputMismatchException;
import java.util.Iterator;
import java.util.Scanner;

public class MessagingApp {
    static Scanner sc = new Scanner(System.in);

    public static void main(String args[]) {
        MessageApp app = new MessageApp("Mini Arratai", "ZOHO");
        boolean flag = true;
        int option = 0;

        app.addCustomer(new Customer("Vinoth", "8925234723"));
        app.addCustomer(new Customer("Nantha kumar", "9159433849"));
        app.addCustomer(new Customer("Siva", "8883943592"));

        System.out.println("Welcome to " + app.appName + " by " + app.companyName);

        while (flag) {
            boolean inputFlag = true;
            while (inputFlag) {
                System.out.println(app.displayMenu());
                System.out.print("Choose any option: ");
                try {
                    option = sc.nextInt();
                    sc.nextLine();
                    inputFlag = false;
                } catch (InputMismatchException e) {
                    System.out.println("Invalid input!");
                    sc.nextLine();
                }
            }
            switch (option) {
                case 1:
                    register(app, sc);
                    System.out.println("Mobile Number Registered Successfully!");
                    break;
                case 2:
                    String mobileNumber = "";
                    System.out.print("Enter your Mobile number: ");
                    mobileNumber = sc.nextLine().trim().replaceAll(" ", "");
                    if (login(app, mobileNumber, sc)) {
                        boolean inputFlag2 = true;
                        System.out.println("Login successful!");

                        while (inputFlag2) {
                            System.out.println(app.showCustomerPage());
                            System.out.println("Choose any option: ");
                            int userOption = sc.nextInt();
                            sc.nextLine();

                            switch (userOption) {
                                case 1:
                                    System.out.println("==============================");
                                    sendMessage(app, mobileNumber);
                                    System.out.println("Message sent to "
                                            + app.getCustomerByNumber(mobileNumber).getName() + " successfully!");
                                    System.out.println("==============================");
                                    break;
                                case 2:
                                    System.out.println("==============================");
                                    System.out.println("Send Messages");
                                    System.out.println(app.showSendMessage(mobileNumber));
                                    System.out.println("==============================");
                                    break;
                                case 3:
                                    System.out.println("==============================");
                                    System.out.println("Received Messages");
                                    System.out.println(app.showReceiveMessage(mobileNumber));
                                    System.out.println("==============================");
                                    break;
                                case 4:
                                    deleteMessages(app, mobileNumber, sc);
                                    break;
                                case 5:
                                    System.out.println(
                                            "\nBack...\n==============================");
                                    inputFlag2 = false;
                                    break;
                                default:
                                    System.out.println(
                                            "\nInvalid input\n==============================");
                            }
                        }

                    } else {
                        System.out.println("Wrong input!");
                    }
                    break;
                case 3:
                    System.out.println("\nExiting\n==============================");
                    flag = false;
                    break;
                default:
                    System.out.println("Invalid option!");
            }
        }
    }

    // =======================================DeleteMessage============================================

    public static boolean deleteMessages(MessageApp app, String mobileNumber, Scanner sc) {
        boolean flag = true;
        int userOption = 0;
        while (flag) {
            System.out.println(app.showDeleteOptions());
            System.out.print("Choose any option: ");
            userOption = sc.nextInt();
            sc.nextLine();

            switch (userOption) {
                case 1:
                    System.out.println(app.showSendMessage(mobileNumber));
                    System.out.print("Enter the Message Id to delete: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    Customer receiver = null;
                    Iterator<Message> list = app.getCustomerByNumber(mobileNumber).sendMessages.iterator();
                    while (list.hasNext()) {
                        Message m = list.next();
                        if (m.getMessageId() == id) {
                            receiver = m.getReceiver();
                            app.getCustomerByNumber(mobileNumber).removeSendMessage(m);
                        }
                    }
                    if (receiver != null) {
                        list = receiver.sendMessages.iterator();
                        while (list.hasNext()) {
                            Message m = list.next();
                            if (m.getMessageId() == id) {
                                receiver.removeReceiveMessage(m);
                            }
                        }
                    }
                    System.out.println("Message Deleted Successfully!");
                    break;
                case 2:
                    System.out.println(app.showReceiveMessage(mobileNumber));
                    System.out.print("Enter the Message Id to delete: ");
                    id = sc.nextInt();
                    sc.nextLine();
                    list = app.getCustomerByNumber(mobileNumber).receivedMessages.iterator();
                    while (list.hasNext()) {
                        Message m = list.next();
                        if (m.getMessageId() == id) {
                            app.getCustomerByNumber(mobileNumber).removeReceiveMessage(m);
                        }
                    }
                    System.out.println("Message Deleted Successfully!");
                    break;
                case 3:
                    app.getCustomerByNumber(mobileNumber).clearSendMessages();
                    System.out.println("All Send Messages are Deleted");
                    break;
                case 4:
                    app.getCustomerByNumber(mobileNumber).clearReceiveMessages();
                    System.out.println("All Received Messages are Deleted");
                    break;
                case 5:
                    System.out.println("Back...");
                    flag = false;
                    break;
                default:
                    System.out.println("Invalid input!");
            }
        }
        return true;
    }

    // ======================================sendMessage===============================================

    public static boolean sendMessage(MessageApp app, String mobileNumber) {
        String recevierNumber = "";
        String message = "";
        System.out.print("Enter receiver Mobile number: ");
        recevierNumber = sc.nextLine().trim().replaceAll(" ", "");
        System.out.println("Enter your Message here...");
        message = sc.nextLine().trim();
        app.sendMessage(mobileNumber, recevierNumber, message);
        return true;
    }

    // ======================================Login==================================================

    public static boolean login(MessageApp app, String mobileNumber, Scanner sc) {
        return app.checkIsAlreadyExists(mobileNumber);
    }

    // ============================================Register=============================================

    public static boolean register(MessageApp app, Scanner sc) {
        String mobileNumber = "";
        String name = "";
        boolean flag = true;
        while (flag) {
            System.out.print("Enter your name: ");
            name = sc.nextLine().trim().toUpperCase();
            if (!name.isEmpty()) {
                flag = false;
            } else {
                System.out.println("Invalid input!");
            }
        }

        flag = true;
        while (flag) {
            System.out.print("Enter your Mobile number: ");
            mobileNumber = sc.nextLine().trim().replaceAll(" ", "");
            if (checkIsNum(mobileNumber, 12)) {
                if (!app.checkIsAlreadyExists(mobileNumber)) {
                    app.addCustomer(new Customer(name, mobileNumber));
                    flag = false;
                } else {
                    System.out.println("This number already exists!");
                }
            } else {
                System.out.println("Invalid Mobile number!");
            }
        }
        return true;
    }

    // ================================================CheckMethods===================================

    static boolean checkIsNum(String str, int digits) {
        if (str.length() < 10 || str.length() > digits) {
            return false;
        }
        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) == '0' || str.charAt(i) == '1' || str.charAt(i) == '2' || str.charAt(i) == '3'
                    || str.charAt(i) == '4'
                    || str.charAt(i) == '5' || str.charAt(i) == '6' || str.charAt(i) == '7' || str.charAt(i) == '8'
                    || str.charAt(i) == '9') {
                continue;
            } else {
                return false;
            }
        }
        return true;
    }
}
