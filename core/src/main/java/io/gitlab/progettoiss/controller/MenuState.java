package io.gitlab.progettoiss.controller;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import io.gitlab.progettoiss.model.Uroboro;
import io.gitlab.progettoiss.view.MenuView;
import io.gitlab.progettoiss.view.ScreenViewFactory;

/**
 * La classe {@code MenuState} gestisce la sequenza di avvio di una nuova partita.
 * Questa classe utilizza la UI fornita da {@link MenuView} e segue il pattern di design State.
 */
public class MenuState extends ScreenState {
    private MenuView view;

    /**
     * Costruttore della classe MenuState.
     * Inizializza la schermata del menù e la musica in background.
     * Configura anche i listener per i vari bottoni del menù.
     *
     * @param controller il controller che gestisce gli stati del gioco.
     * @param game l'istanza del gioco corrente.
     */
    public MenuState(ScreenController controller, Uroboro game) {
        super(controller, game);
        this.view = (MenuView)ScreenViewFactory.createView("Menu");
    }

    public void configureListeners() {
        view.getStartButton().addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                controller.setState(new NewGameState(controller, game));
                controller.changeState();
            }
        });
        view.getLoadButton().addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                controller.setState(new LoadGameState(controller, game));
                controller.changeState();
            }
        });
        view.getSettingsButton().addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                controller.setState(new SettingsState(controller, game));
                controller.changeState();
            }
        });
        view.getExitButton().addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) { Gdx.app.exit(); }
        });
    }

    /**
     * Mostra la schermata del menù e avvia la musica in loop.
     * Imposta il processore di input per la schermata del menù.
     * La musica viene reimposta in caso si ritorna su questo stato da quello di Gameplay
     */
    @Override
    public void show() {
        Gdx.input.setInputProcessor(view.getStage());
        game.audioManager.play(true);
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
