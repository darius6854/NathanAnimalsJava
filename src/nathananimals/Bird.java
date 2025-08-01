package nathananimals;

public class Bird extends AnimalsTools {
    public Bird(String name, String species, String live) {
        super(name, species, live, "bird.wav", "Chirp!");
    }

    @Override
    public void move() {
        System.out.println("Fly");
    }
}
