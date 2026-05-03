package io.gitlab.progettoiss.controller;

import com.badlogic.gdx.audio.Music;

/**
 * La classe {@code AudioManager} gestisce la riproduzione di tutto l'audio del gioco.
 * Utilizza il pattern Singleton per garantire un'unica istanza.
 */
public class AudioManager {
    private static AudioManager instance;
    private Music music;
    private float volume;

    /**
     * Restituisce l'istanza singleton di AudioManager.
     * Se non esiste, ne crea una nuova.
     *
     * @param music  Musica iniziale da riprodurre.
     * @param volume Volume iniziale della musica.
     * @return L'istanza di AudioManager.
     */
    public static AudioManager getInstance(Music music, float volume) {
        if (instance == null) {
            instance = new AudioManager(music, volume);
        }
        return instance;
    }

    /**
     * Costruttore privato di AudioManager.
     *
     * @param music  Musica iniziale da riprodurre.
     * @param volume Volume iniziale della musica.
     */
    private AudioManager(Music music, float volume) {
        this.music = music;
        this.volume = volume;
    }

    /**
     * Costruttore pubblico vuoto per test.
     */
    public AudioManager() {}

    /**
     * Avvia la riproduzione della musica.
     *
     * @param loop Se {@code true}, imposta la musica in loop.
     */
    public void play(boolean loop) {
        music.setLooping(loop);
        music.setVolume(volume);
        music.play();
    }

    /**
     * Riprende la riproduzione della musica.
     */
    public void resume() {
        this.music.play();
    }

    /**
     * Ferma la riproduzione della musica.
     */
    public void stop() {
        this.music.stop();
    }

    /**
     * Imposta una nuova musica in coda senza riprodurla.
     *
     * @param music Nuova musica da mettere in coda.
     */
    public void queue(Music music) {
        this.music = music;
    }

    /**
     * Ferma la musica attuale, imposta una nuova musica e la riproduce.
     *
     * @param music Nuova musica da riprodurre.
     * @param loop  Se {@code true}, imposta la musica in loop.
     */
    public void stopQueuePlay(Music music, Boolean loop) {
        stop();
        queue(music);
        play(loop);
    }

    /**
     * Ferma temporaneamente la musica attuale, riproduce un suono specificato e al termine riprende la musica.
     *
     * @param sound Suono da riprodurre.
     */
    public void randomPlayStopping(final Music sound) {
        this.music.pause();
        sound.setVolume(volume);
        sound.play();
        sound.setOnCompletionListener(music -> {
            sound.stop();
            resume();
        });
    }

    /**
     * Riproduce un suono specificato con volume ridotto.
     *
     * @param sound Suono da riprodurre.
     */
    public void randomPlay(final Music sound) {
        sound.setVolume((volume / 9) * 7);
        sound.play();
    }

    /**
     * Imposta un nuovo volume per la musica.
     *
     * @param newVolume Nuovo valore del volume.
     */
    public void setVolume(float newVolume) {
        this.volume = newVolume;
        music.setVolume(newVolume);
    }

    /**
     * Restituisce il volume attuale della musica.
     *
     * @return Il volume attuale della musica.
     */
    public float getVolume() {
        return music.getVolume();
    }
}
