public  abstract  class Animal
{

    public abstract void sound();

    public class Dog extends Animal{
        @Override
        public void sound() {
            System.out.println("Dog");
        }
    }

    public class Cat extends Animal{
        @Override
        public void sound() {
            System.out.println("Cat");
        }
    }

    public class Wolf extends Animal{
        @Override
        public void sound() {
            System.out.println("Wolf");
        }
    }

    public class AnimalFactory {

        public Animal getAnimal(String type)
        {
            if (type.equalsIgnoreCase("Dog")){
                return new Dog();
            } else if (type.equalsIgnoreCase("Cat")) {
                return new Cat();
            } else if (type.equalsIgnoreCase("Wolf")) {
                return new Wolf();

            }
            return null;
        }
    }
}
