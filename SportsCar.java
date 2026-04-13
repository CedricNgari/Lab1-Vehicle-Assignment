class SportsCar extends Vehicle implements Automobile {

    public SportsCar(String brand) {
        super(brand);
    }

    @Override
    void accelerate() {
        speed += 30;
        System.out.println("SportsCar accelerating to " + speed);
    }

    @Override
    void stop() {
        speed = 0;
        System.out.println("SportsCar stopped.");
    }

    @Override
    void gas() {
        System.out.println("SportsCar refueling.");
    }

    @Override
    public void openTrunk() {
        System.out.println("SportsCar trunk opened.");
    }

    @Override
    public void playMusic() {
        System.out.println("SportsCar playing music.");
    }
}