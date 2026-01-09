public class Pizza
{
    private String size;
    private boolean cheese;
    private boolean pepperoni;

    public String getSize() {
        return size;
    }

    public boolean isCheese() {
        return cheese;
    }

    public boolean isPepperoni() {
        return pepperoni;
    }

    public Pizza(PizzaBuilder builder)
    {
            this.size = builder.pizzaSize;
            this.cheese = builder.pizzaCheese;
            this.pepperoni = builder.pizzaPepperoni;
    }
    public static class PizzaBuilder{

        private String pizzaSize;
        private boolean pizzaCheese;
        private boolean pizzaPepperoni;


        public PizzaBuilder(String size)
        {
            this.pizzaSize = size;
        }

        public PizzaBuilder addCheese()
        {
            this.pizzaCheese = true;
            return this;
        }
        public PizzaBuilder addPepperoni()
        {
            this.pizzaPepperoni = true;
            return this;
        }

        public Pizza build()
        {
            return new Pizza(this);
        }
    }
}
