package herowars;

public class AudioSingleton {


        private static final SoundThread instance = new SoundThread();

        // private constructor to avoid client applications using the constructor
        private AudioSingleton(){}


        public static SoundThread getInstance() {
            return instance;

        }
    }

