public class UserBestPractice {
    public void createUser() {


    }

    interface PaymentProcessor {
        void processPayment(double amount);
    }

    public class creditCardPaymentProcessor implements PaymentProcessor {

        @Override
        public void processPayment(double amount) {

        }
    }

    public class PaPalPaymentProcessor implements PaymentProcessor {

        @Override
        public void processPayment(double amount) {
            // TODO Auto-generated method stub

        }

    }

    public interface workable {
        void work();
    }

    public interface Eatable {
        void eat();
    }
      public interface Sleepable{
            void sleep();
        }

    public interface  Manageable{
        void manage();
    }
}

