package io.gitlab.progettoiss.view;

import com.badlogic.gdx.scenes.scene2d.Stage;

/**
 * Interfaccia che rappresenta una vista per uno Screen nel gioco.
 * Definisce i metodi essenziali per inizializzare, renderizzare e gestire le risorse della View, compatibili con l'interfaccia Screen degli State.
 */
public interface ScreenView {

    /**
     * Inizializza gli elementi UI delle View.
     * Si occupa di instanziare e posizionare componenti di scene2d come Label, TextButton, Table, Window, Stage, Slider ed altri
     */
    void initVisual();

    /**
     * Renderizza il contenuto della View.
     * In genre pulisce lo schermo e poi renderizza gli elementi nell'ordine di visualizzazione corretto
     *
     * @param delta Il tempo trascorso dall'ultimo frame, utile per aggiornare gli elementi animati.
     */
    void render(float delta);

    /**
     * Libera le risorse grafiche allocate dalla View.
     */
    void dispose();

    /**
     * Restituisce lo Stage associato alla View.
     * In alcune View con più Stage non viene usato in favore di get specifici
     *
     * @return Lo Stage della vista.
     */
    Stage getStage();
}
