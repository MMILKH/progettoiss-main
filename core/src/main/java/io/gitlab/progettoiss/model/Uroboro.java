package io.gitlab.progettoiss.model;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx;
import io.gitlab.progettoiss.controller.*;

import java.util.Arrays;

/**
 * La classe {@code Uroboro} gestisce l'istanza del gioco.
 * Essa rappresenta il modello centrale del gioco e implementa il pattern Singleton.
 * Questa classe è invocata dai controller per attingere ad informazioni contenute nei vari manager.
 *
 * @see ScreenController
 * @see SaveManager
 * @see AudioManager
 * @see MapManager
 */
public class Uroboro extends Game {
    private static Uroboro instance;
    public ScreenController controller;
    public String configpath = "uroboroSettings";
    public SaveManager saveManager;
    public AudioManager audioManager;
    public MapManager mapManager;

    public static Uroboro getInstance() {
        if (instance == null) {
            instance = new Uroboro();
        }
        return instance;
    }

    /**
     * Metodo chiamato quando il gioco viene creato.
     * Inizializza gli oggetti saveManager, audioManager e controller
     * Carica le preferenze di salvataggio e imposta la schermata iniziale del gioco.
     */
    @Override
    public void create() {
        saveManager = SaveManager.getInstance(this);
        saveManager.loadPrefs();

        audioManager = AudioManager.getInstance(Gdx.audio.newMusic(Gdx.files.internal("sound/ost/ostMenu.mp3")), saveManager.getVolume());

        controller = new ScreenController(this);
        controller.setScreen();
        controller.configureListeners();
    }

    /**
     * Metodo dummy per Test
     */
    public void createDummy() {
        audioManager = new AudioManager();
        saveManager = SaveManager.getInstance(this);
        saveManager.loadPrefs();
    }

    /**
     * Funzione per iniziare una nuova partita.
     * Imposta la musica e la mappa iniziali.
     * Cambia lo stato e passa alla schermata di gioco.
     */
    public void startGame() {
        audioManager.setVolume(saveManager.getVolume());
        audioManager.stopQueuePlay(Gdx.audio.newMusic(Gdx.files.internal("sound/ost/ostGame.mp3")), true);

        mapManager = MapManager.getInstance();
        mapManager.loadMap("maps/mappaAppartamento/Appartamento.tmx", Arrays.asList(saveManager.getItemParsed()));

        controller.setState(new GameplayState(controller, this, mapManager));
        controller.changeState();
    }

    /**
     * Funzione per caricare una partita precedentemente salvata.
     * Imposta la musica corretta in base alla mappa caricata e carica la mappa salvata.
     * Cambia lo stato e passa alla schermata di gioco.
     *
     * @param map la mappa salvata da caricare.
     * @param pos la posizione del giocatore salvata nella mappa da caricare.
     */
    public void loadGame(String map, float[] pos) {
        if (map.equals("maps/mappaFine/Fine.tmx")) { audioManager.stopQueuePlay(Gdx.audio.newMusic(Gdx.files.internal("sound/ost/ostFine.mp3")), true); }
        else { audioManager.stopQueuePlay(Gdx.audio.newMusic(Gdx.files.internal("sound/ost/ostGame.mp3")), true); }

        mapManager = MapManager.getInstance();
        mapManager.loadMap(map, Arrays.asList(saveManager.getItemParsed()));

        controller.setState(new GameplayState(controller, this, mapManager, pos));
        controller.changeState();
    }
}
