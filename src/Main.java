//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        PaymentTransaction paymentTransaction = new PaymentTransaction();
        paymentTransaction.getTransactionDetails();
        DataBaseConnection dataBaseConnection = DataBaseConnection.getInstance();

        System.out.println(dataBaseConnection+"");
        Pizza pizza = new Pizza.PizzaBuilder("Large")
                .addCheese()
                .addPepperoni()
                .build();

        System.out.println("Pizza created with size: " + pizza.getSize() + " Cheese: " + pizza.isCheese() + " Pepperoni: " + pizza.isPepperoni());

        Computer computer = new Computer.ComputerBuilder("16GB","512GB")
                .addBlueth()
                .addGrahicsCard()
                .build();

        System.out.println("Computer created with CPU: " + computer.getCpu() + " RAM: " + computer.getRam() +computer.isBluetooth()
                +" "+ computer.isGraphicsCard());


    }

}