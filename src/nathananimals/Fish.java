package nathananimals;

public class Fish extends AnimalsTools {
    public Fish(String name, String species, String live) {
        super(name, species, live, "fish.wav", "Blub blub...");
    }

    @Override
    public void move() {
        System.out.println("Swim");
    }
}
