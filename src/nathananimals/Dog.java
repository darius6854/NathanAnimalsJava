package nathananimals;

public class Dog extends AnimalsTools {
    public Dog(String name, String species, String live) {
        super(name, species, live, "dog.wav", "Bark!");
    }

    @Override
    public void move() {
        System.out.println("Run");
    }
}
