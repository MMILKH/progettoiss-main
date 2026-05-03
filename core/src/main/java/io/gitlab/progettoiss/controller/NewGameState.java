package io.gitlab.progettoiss.controller;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;
import io.gitlab.progettoiss.model.Uroboro;
import io.gitlab.progettoiss.view.NewGameView;
import io.gitlab.progettoiss.view.ScreenViewFactory;

/**
 * La classe {@code NewGameSate} gestisce la sequenza di avvio di una nuova partita.
 * Questa classe utilizza la UI fornita da {@link NewGameView} e segue il pattern di design State.
 */
public class NewGameState extends ScreenState {
    private NewGameView view;
    private boolean nomeInserito = false;

    /**
     * Costruttore della classe NewGameState.
     * Imposta la schermata corrente come NewGameView e avvia la musica di background.
     * Alla fine, configura i listeners per gli eventi della UI.
     *
     * @param controller Il controller principale del gioco.
     * @param game L'istanza del gioco Uroboro.
     */
    public NewGameState(ScreenController controller, Uroboro game) {
        super(controller, game);
        this.view = (NewGameView) ScreenViewFactory.createView("NewGame");
    }

    public void configureListeners() {
        view.getTextField().setTextFieldListener((e, key) -> {
            if (key == '\r' || key == '\n') {
                if (!nomeInserito) {
                    if (view.getTextField().getText().isEmpty()) {
                        view.getTextField().setText("");
                        view.getTextField().setMessageText("Inserisci un nome non vuoto!");
                    } else {
                        view.getIntroTextTable().addAction(Actions.sequence(
                            Actions.alpha(0),
                            Actions.fadeIn(1)
                        ));
                        // Inizializza uno slot di salvataggio libero
                        inizializeSave(view.getTextField().getText());
                        // Scambia le 2 tabelle nella View
                        view.getInputTable().setVisible(false);
                        view.getIntroTextTable().setVisible(true);
                        // Effettua il lampeggio della scritta di await
                        view.getAwaitMessage().addAction(Actions.sequence(
                            Actions.forever(
                                Actions.sequence(
                                    Actions.fadeOut(1),
                                    Actions.fadeIn(1)
                                )
                            )
                        ));
                        nomeInserito = true;
                    }
                }
                else { game.startGame(); }
            }
        });
    }

    /**
     * Inizializza il file di salvataggio nel primo slot vuoto trovato.
     * In caso di ettore, salva una nuova partita con le prime coordinate "safe" del gioco.
     *
     * @param nome Il nome da salvare.
     */
    public void inizializeSave(String nome) {
        if (game.saveManager.getSLOT1name() == null) {
            game.saveManager.saveNameSlot1(nome);
        } else if (game.saveManager.getSLOT2name() == null) {
            game.saveManager.saveNameSlot2(nome);
        } else if (game.saveManager.getSLOT3name() == null) {
            game.saveManager.saveNameSlot3(nome);
        }
        game.saveManager.saveMap("maps/mappaAppartamento/Appartamento.tmx", new Vector2(21,13));
    }

    /**
     * Mostra la schermata di gioco, configurando l'input.
     * Se ci sono salvataggi già esistenti in tutti gli slot, passa allo stato di caricamento del gioco.
     */
    @Override
    public void show() {
        Gdx.input.setInputProcessor(view.getStage());
        if (game.saveManager.getSLOT1name() != null &&
            game.saveManager.getSLOT2name() != null &&
            game.saveManager.getSLOT3name() != null) {
            controller.setState(new LoadGameState(controller, game));
            controller.changeState();
        }
    }

    @Override
    public void render(float delta) {
        view.render(delta);
    }

    @Override
    public void resize(int width, int height) {
        view.getStage().getViewport().update(width, height, true);
    }

    @Override
    public void hide() {
        dispose();
    }

    @Override
    public void pause() {}

    @Override
    public void resume() {}

    @Override
    public void dispose() {
        view.dispose();
    }
}
