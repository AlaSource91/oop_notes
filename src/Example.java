public class Example {

    interface  oldInterface {
        void oldMethod();
    }
    interface newInterface{
        void newMethod();
    }

    class AdapterClass implements newInterface{

        private oldInterface oldInterface;

        public AdapterClass(oldInterface oldInterface) {
            this.oldInterface = oldInterface;
        }

        @Override
        public void newMethod() {

            oldInterface.oldMethod();
        }
    }

    public interface Coffee {
        double cost();
        String description();
    }

    public class SimpleCoffee implements Coffee
    {

        @Override
        public double cost() {
          return 2.0;
        }

        @Override
        public String description() {
            return "SimpleCoffee";
        }
    }

   public class MilkDecorator implements Coffee{
        private Coffee coffee;

        MilkDecorator(Coffee coffee)
        {
            this.coffee = coffee;
        }

       @Override
       public double cost() {
           return coffee.cost() + 0.5;
       }

       @Override
       public String description() {
           return coffee.description() + ", Milk";
       }
   }
}
