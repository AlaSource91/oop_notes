
// This is a simple User class with basic methods.
public class User {
    public void createUser() {
        System.out.println("This is an empty User class.");
    }

    public void saveToDatabase() {
        System.out.println("Saving user to database.");
    }

    public void sendEmail() {
        System.out.println("Sending email to user.");
    }

    //Open Close principle violation example

    //Bad Example
    class PaymentProcessor {

        public void processPayment(String paymentType, double amount) {
            if (paymentType.equalsIgnoreCase("CreditCard")) {
                //Process credit card payment
            } else if (paymentType.equalsIgnoreCase("PayPal")) {
                //Process PayPal payment
            }
        }
    }

    //Bad Example
    //Interface Segregation Principle Violation
    public interface worker {
        void work();

        void eat();

        void sleep();

        void manage();
    }
}

