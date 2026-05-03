package io.gitlab.progettoiss.controller;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import io.gitlab.progettoiss.model.Uroboro;
import io.gitlab.progettoiss.view.ScreenViewFactory;
import io.gitlab.progettoiss.view.SettingsView;

/**
 * Classe che gestisce lo stato delle impostazioni nel gioco.
 * Utilizza la UI fornita da {@link SettingsView}.
 * Implementa il pattern State per gestire il cambiamento di schermate nel gioco.
 */
public class SettingsState extends ScreenState {
    private SettingsView view;

    /**
     * Costruttore della classe SettingsState.
     * Inizializza la vista associata alle impostazioni e configura i listener per
     * gli elementi interattivi presenti nella schermata.
     *
     * @param controller Il controller principale che gestisce il cambio di stato.
     * @param game L'istanza del gioco che gestisce le risorse globali.
     */
    public SettingsState(ScreenController controller, Uroboro game) {
        super(controller, game);
        this.view = (SettingsView) ScreenViewFactory.createView("Settings");
        loadSlider();
    }

    /**
     * Carica il valore iniziale del volume nello slider
     */
    public void loadSlider() {
        view.getMuteSlider().setValue(game.audioManager.getVolume());
    }

    public void configureListeners() {
        view.getWindowButton().addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                game.saveManager.toggleFullscreen();
            }
        });
        view.getMuteSlider().addListener(new ChangeListener() {
            @Override
            public void changed(ChangeListener.ChangeEvent event, Actor actor) {
                float newVolume = view.getMuteSlider().getValue();
                game.saveManager.saveVolume(newVolume);
                game.audioManager.setVolume(newVolume);
                view.setMuteSliderValue(newVolume);
            }
        });
        view.getMuteButton().addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                game.saveManager.saveVolume(0f);
                game.audioManager.setVolume(0f);
                view.setMuteSliderValue(0f);
            }
        });
        view.getMaxVolumeButton().addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                game.saveManager.saveVolume(1f);
                game.audioManager.setVolume(1f);
                view.setMuteSliderValue(1f);
            }
        });
        view.getVSyncButton(game.saveManager.getVSync()).addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                game.saveManager.toggleVSync();
                view.toggleVSyncButton(!game.saveManager.getVSync());
            }
        });
        view.getReturnButton().addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                controller.setState(new MenuState(controller, game));
                controller.changeState();
            }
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

    /**
     * Gestisce il ridimensionamento della schermata delle impostazioni.
     *
     * @param width La nuova larghezza della finestra.
     * @param height La nuova altezza della finestra.
     */
    @Override
    public void resize(int width, int height) {
        view.getStage().getViewport().update(width, height, true);
        view.getBackgroundImage().setSize(width, height);
    }

    @Override
    public void hide() {
        dispose();
    }

    @Override
    public void pause() {
    }

    @Override
    public void resume() {
    }

    @Override
    public void dispose() {
        view.dispose();
    }
}
