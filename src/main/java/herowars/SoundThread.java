package herowars;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import java.io.File;

public class SoundThread implements  Runnable{
    final static Logger logger = LogManager.getLogger(SoundThread.class);
    private Clip clip;

    public void init(String filePath) {
        try {
            File musicSource = new File(filePath);
            if (musicSource.exists()) {
                AudioInputStream audioInputStream = AudioSystem.getAudioInputStream(musicSource);
                this.clip = AudioSystem.getClip();
                this.clip.open(audioInputStream);
                logger.info("Music was not loaded");

            } else {
                logger.info("Soundfile not found");

            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void run() {
        logger.info("Music is now playing");
        clip.start();
        clip.loop(Clip.LOOP_CONTINUOUSLY);
    }

}
