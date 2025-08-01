package nathananimals;

public class Frog extends AnimalsTools {
    public Frog(String name, String species, String live) {
        super(name, species, live, "frog.wav", "Ribbit!");
    }

    @Override
    public void move() {
        System.out.println("Jump");
    }
}
