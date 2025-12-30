package seng201.team0.services;

import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;

import java.net.URISyntaxException;

/**
 * The MusicManager class manages the background music of the application.
 * It provides methods to play, pause, resume, and toggle the music.
 */
public class MusicManager {
    private static MediaPlayer mediaPlayer;
    private static boolean isPaused = false;

    /**
     * Returns the current playing/pause status of the music.
     *
     * @return true if the music is paused, false otherwise.
     */
    public static boolean isPaused() {
        return isPaused;
    }

    /**
     * Plays the background music for the application.
     */
    public void playMusic() {
        try {
            Media media = new Media(getClass()
                    .getResource("/music/Kevin_Macleod_Monkeys_Spinning_Monkeys.mp3").toURI().toString());
            mediaPlayer = new MediaPlayer(media);
            mediaPlayer.setVolume(0.1);
            mediaPlayer.setCycleCount(MediaPlayer.INDEFINITE); // Loop the music
            mediaPlayer.play();
        } catch (URISyntaxException e) {
            e.printStackTrace();
        }
    }

    /**
     * Pauses the background music.
     */
    public static void pauseMusic() {
        if (mediaPlayer != null) {
            mediaPlayer.pause();
        }
    }

    /**
     * Resumes the background music from where it was paused.
     */
    public static void resumeMusic() {
        if (mediaPlayer != null) {
            mediaPlayer.play();
        }
    }

    /**
     * Toggles between pausing and resuming the background music.
     * If the music is paused, it resumes. If it is playing, it pauses.
     */
    public static void togglePause() {
        if (isPaused) {
            resumeMusic();
            isPaused = false;
        } else {
            pauseMusic();
            isPaused = true;
        }
    }
}
