class Sedan extends Vehicle implements Automobile {

    public Sedan(String brand) {
        super(brand);
    }

    // Overriding
    @Override
    void accelerate() {
        speed += 15;
        System.out.println("Sedan accelerating to " + speed);
    }

    // Overloading
    void accelerate(int increment) {
        speed += increment;
        System.out.println("Sedan accelerating with custom speed to " + speed);
    }

    @Override
    void stop() {
        speed = 0;
        System.out.println("Sedan stopped.");
    }

    @Override
    void gas() {
        System.out.println("Sedan refueling.");
    }

    @Override
    public void openTrunk() {
        System.out.println("Sedan trunk opened.");
    }

    @Override
    public void playMusic() {
        System.out.println("Sedan playing music.");
    }
}