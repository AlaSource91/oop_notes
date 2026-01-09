public class Computer {
    //cpu,graphicsCard , ram , bluethooth,

    private String cpu;
    private String ram;
    private boolean graphicsCard;
    private boolean bluetooth;

    private Computer(ComputerBuilder builder)
    {
        this.cpu = builder.cpu;
        this.ram = builder.ram;
        this.graphicsCard = builder.graphicsCard;
        this.bluetooth = builder.bluetooth;
    }
    public String getCpu() {
        return cpu;
    }

    public String getRam() {
        return ram;
    }

    public boolean isGraphicsCard() {
        return graphicsCard;
    }

    public boolean isBluetooth() {
        return bluetooth;
    }

    public static class ComputerBuilder{

        private String cpu;
        private String ram;
        private boolean graphicsCard;
        private boolean bluetooth;
        public ComputerBuilder(String cpu, String ram  )
        {
             this.cpu = cpu;
             this.ram = ram;
        }

        public ComputerBuilder addGrahicsCard()
        {
            this.graphicsCard = true;
            return this;
        }

        public ComputerBuilder addBlueth(){
            this.bluetooth = true;
            return this;
        }

        public Computer build()
        {
            return new Computer(this);
        }
    }
}

