interface Notifier {                                   // the interface (the contract)
    String send(String message);
}

class EmailNotifier implements Notifier {
    @Override
    public String send(String message) {
        return "Email sent: " + message;
    }
}

class SmsNotifier implements Notifier {
    @Override
    public String send(String message) {
        return "SMS sent: " + message;
    }
}

class OrderService {
    private final Notifier notifier;                   // OrderService HAS-A Notifier

    OrderService(Notifier notifier) {                  // the notifier comes in from outside
        this.notifier = notifier;
    }

    String placeOrder(String item) {
        return "Order placed for " + item + " -> " + notifier.send("Your " + item + " is confirmed");
    }
}

public class J0162 {
    public static void main(String[] args) {
        OrderService s1 = new OrderService(new EmailNotifier());
        OrderService s2 = new OrderService(new SmsNotifier());
        System.out.println(s1.placeOrder("Laptop"));                            // P1  Order placed for laptop -> Email sent: Your laptop is confirmed
        System.out.println(s2.placeOrder("Phone"));                             // P2  Order placed for phone -> Sms sent: Your phone is comfirmed

        Notifier n = new SmsNotifier();
        OrderService s3 = new OrderService(n);
        OrderService s4 = new OrderService(n);
        System.out.println(s3.placeOrder("Pen").equals(s4.placeOrder("Pen")));  // P3 True
        System.out.println(n instanceof EmailNotifier);                         // P4 False

        // OrderService s5 = new OrderService();                                // P5 No value passed. Compile time
        // OrderService s6 = new OrderService(null); s6.placeOrder("Bag");      // P6 NPE runtime 

        // P7 (one line, own words): to add a WhatsAppNotifier, which classes change and which do not?
    }
}
//P7 : 
// class WaNotifier implements Notifier {
//     @Override
//     public String send(String message) {
//         return "WhatsApp message sent: " + message;
//     }
// }

//Oyutput : 
// Order placed for Laptop -> Email sent: Your Laptop is confirmed
// Order placed for Phone -> SMS sent: Your Phone is confirmed
// true
// false