package nathananimals;

import java.io.File;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;

public class AnimalsTools {
    protected String name;
    protected String species;
    protected String live;
    protected String soundFile;
    protected String soundText;

    public AnimalsTools(String name, String species, String live, String soundFile, String soundText) {
        this.name = name;
        this.species = species;
        this.live = live;
        this.soundFile = soundFile;
        this.soundText = soundText;
    }

    public void introduce() {
        System.out.println("\nHello! I am " + name + ".");
        System.out.println("I am a " + species + ".");
        System.out.println("I live in/on the " + live + ".");
        playSound();
        move();
    }

    public void playSound() {
        System.out.println("Sound: " + soundText);
        playAudio(soundFile);
    }

    public void move() {
        System.out.println("This animal moves in some way.");
    }

    protected void playAudio(String filename) {
        try {
            File file = new File(filename);
            if (!file.exists()) {
                System.out.println("Sound file not found: " + filename);
                return;
            }
            Clip clip = AudioSystem.getClip();
            clip.open(AudioSystem.getAudioInputStream(file));
            clip.start();
            Thread.sleep(clip.getMicrosecondLength() / 1000);
        } catch (Exception e) {
            System.out.println("Could not play sound: " + filename);
        }
    }
}
