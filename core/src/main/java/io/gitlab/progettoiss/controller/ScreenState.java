package io.gitlab.progettoiss.controller;

import com.badlogic.gdx.Screen;
import io.gitlab.progettoiss.model.Uroboro;

/**
 * La classe {@code ScreenState} è una classe astratta che implementa l'interfaccia {@link Screen}.
 * Fornisce un modello di base per le schermate del gioco, permettendo di gestire vari stati dello schermo
 * Ogni istanza di questa classe è associata a un {@link ScreenController} che gestisce la logica dello schermo
 * e a un'istanza di {@link Uroboro}, che rappresenta il gioco stesso.
 */
public abstract class ScreenState implements Screen {
    ScreenController controller;
    Uroboro game;

    /**
     * Costruttore della classe {@code ScreenState}.
     *
     * @param controller il controller dello schermo
     * @param game l'istanza del gioco {@code Uroboro}
     */
    public ScreenState(ScreenController controller, Uroboro game) {
        this.controller = controller;
        this.game = game;
    }

    /**
     * Metodo chiamato quando lo schermo viene visualizzato.
     * In genere setta l'input processor sullo stage della View relativo allo State
     */
    @Override
    public void show() {}

    /**
     * Metodo chiamato per eseguire il rendering dello schermo.
     *
     * @param v il delta del tempo per il rendering
     */
    @Override
    public void render(float v) {}

    /**
     * Metodo chiamato quando lo schermo viene ridimensionato.
     *
     * @param i la nuova larghezza dello schermo
     * @param i1 la nuova altezza dello schermo
     */
    @Override
    public void resize(int i, int i1) {}

    @Override
    public void pause() {}

    @Override
    public void resume() {}

    /**
     * Metodo chiamato quando lo schermo viene nascosto.
     * In genere chiama sempre il metodo {@see dispose}
     */
    @Override
    public void hide() {}

    /**
     * Metodo chiamato per eseguire la pulizia delle risorse quando lo schermo viene eliminato.
     * In genere elimina Stage o alcune istanze di Singleton
     */
    @Override
    public void dispose() {}

    /**
     * Metodo per configurare i listener per gli eventi dei componenti di scene2d istanziati nelle View
     * Che si tratti di TextButton o altri, ricopre tutte le funzionalità di navigazione e logiche del gioco.
     * Ogni State dispone di differenti listener ognuno con specifiche funzionalità.
     */
    public void configureListeners() {}
}
