public class Main {
    public static void main(String[] args) {

        // Create Sedan object
        Sedan sedan = new Sedan("Toyota");

        // Overriding method
        sedan.accelerate();

        // Overloading method
        sedan.accelerate(25);

        sedan.stop();
        sedan.gas();

        sedan.openTrunk();
        sedan.playMusic();

        sedan.displayInfo();
    }
}