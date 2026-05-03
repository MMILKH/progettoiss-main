package io.gitlab.progettoiss.controller;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import io.gitlab.progettoiss.model.Uroboro;
import io.gitlab.progettoiss.view.LoadGameView;
import io.gitlab.progettoiss.view.ScreenViewFactory;

/**
 * La classe {@code MenuState} il menù di caricamento dei salvataggi.
 * Questa classe utilizza la UI fornita da {@link LoadGameView} e segue il pattern di design State.
 */
public class LoadGameState extends ScreenState {
    private LoadGameView view;
    private Boolean slot1;
    private Boolean slot2;
    private Boolean slot3;

    /**
     * Costruttore per della classe LoadGameState.
     * Inizializza la vista di caricamento dei salvataggi e carica gli slot di salvataggio.
     *
     * @param controller il controller principale che gestisce gli stati del gioco
     * @param game il gioco corrente (oggetto Uroboro)
     */
    public LoadGameState(ScreenController controller, Uroboro game) {
        super(controller, game);
        this.view = (LoadGameView) ScreenViewFactory.createView("LoadGame");
        loadSlots();
    }

    /**
     * Carica lo stato attuale degli slot di salvataggio, aggiornando la UI.
     * Imposta la UI degli slot in base alla presenza di dati di salvataggio.
     */
    public void loadSlots() {
        slot1 = false;
        slot2 = false;
        slot3 = false;
        if(game.saveManager.getSLOT1name() != null) {
            view.getNomeSlot1().setText(game.saveManager.getSLOT1name());
            slot1 = true;
        }
        if(game.saveManager.getSLOT2name() != null) {
            view.getNomeSlot2().setText(game.saveManager.getSLOT2name());
            slot2 = true;
        }
        if(game.saveManager.getSLOT3name() != null) {
            view.getNomeSlot3().setText(game.saveManager.getSLOT3name());
            slot3 = true;
        }
    }

    public void configureListeners() {
        view.getBackButton().addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                controller.setState(new MenuState(controller, game));
                controller.changeState();
            }
        });
        view.getDialogLoadButton().addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                if (view.getSelectedSlot() == 1) { game.saveManager.setCurrentSlot(1); }
                if (view.getSelectedSlot() == 2) { game.saveManager.setCurrentSlot(2); }
                if (view.getSelectedSlot() == 3) { game.saveManager.setCurrentSlot(3); }
                game.loadGame(game.saveManager.getMap(), game.saveManager.getPos());
                view.getDialogChoice().hide(Actions.fadeOut(0f));
            }
        });
        view.getDialogDeleteButton().addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                if (view.getSelectedSlot() == 1) {
                    game.saveManager.deleteSlot1();
                    view.getNomeSlot1().setText("VUOTO");
                }
                if (view.getSelectedSlot() == 2) {
                    game.saveManager.deleteSlot2();
                    view.getNomeSlot2().setText("VUOTO");
                }
                if (view.getSelectedSlot() == 3) {
                    game.saveManager.deleteSlot3();
                    view.getNomeSlot3().setText("VUOTO");
                }
                loadSlots();
                view.getDialogChoice().hide(Actions.fadeOut(0f));
            }
        });
        view.getDialogCancelButton().addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) { view.getDialogChoice().hide(Actions.fadeOut(0f)); }
        });
        view.getSlot1Button().addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) { view.showDialog(1, slot1); }
        });
        view.getSlot2Button().addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) { view.showDialog(2, slot2); }
        });
        view.getSlot3Button().addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) { view.showDialog(3, slot3); }
        });
    }

    @Override
    public void show() {
        Gdx.input.setInputProcessor(view.getStage());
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
    public void dispose() {
        view.dispose();
    }
}
