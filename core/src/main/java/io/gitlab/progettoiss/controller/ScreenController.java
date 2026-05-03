package io.gitlab.progettoiss.controller;

import io.gitlab.progettoiss.model.Uroboro;

/**
 * Controllore per la gestione degli schermi nel gioco Uroboro.
 * Questa classe gestisce il cambio di stato tra gli schermi e l'interazione
 * con lo stato corrente dello schermo.
 */
public class ScreenController {
    private ScreenState state;

    /**
     * Costruttore che inizializza il controller dello schermo.
     * All'inizio (avvio del gioco), lo stato è impostato su un MenuState.
     *
     * @param game il gioco Uroboro.
     */
    public ScreenController(Uroboro game) {
        this.state = new MenuState(this, game);
    }

    public void show() { state.show(); }

    public void render(float v) { state.render(v); }

    public void resize(int i, int i1) { state.resize(i, i1); }

    public void pause() { state.pause(); }

    public void resume() { state.resume(); }

    public void hide() { state.hide(); }

    public void dispose() { state.dispose(); }

    /**
     * Cambia lo stato corrente dello schermo, configurando il nuovo schermo.
     * Questo metodo aggiorna lo schermo e chiama configureListeners
     */
    public void changeState() {
        setScreen();
        configureListeners();
    }

    public void configureListeners() { state.configureListeners(); }

    /**
     * Imposta un nuovo stato per il controller dello schermo.
     *
     * @param state il nuovo stato da impostare.
     */
    public void setState(ScreenState state) { this.state = state; }

    /**
     * Imposta lo schermo corrente nel gioco.
     */
    public void setScreen() {
        this.state.game.setScreen(this.state);
    }
}
