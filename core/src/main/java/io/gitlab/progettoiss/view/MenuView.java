package io.gitlab.progettoiss.view;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.freetype.FreeTypeFontGenerator;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.*;
import com.badlogic.gdx.utils.Align;
import com.badlogic.gdx.utils.Scaling;
import com.badlogic.gdx.utils.viewport.Viewport;

/**
 * La classe {@code MenuView} rappresenta la vista del menu principale del gioco.
 * Gestisce la UI per lo stato MenuState, incluse le interazioni con i bottoni di navigazione.
 * Implementa il Pattern Factory Method per la creazione e gestione degli elementi grafici.
 */
public class MenuView implements ScreenView {
    private Stage stage;
    private Skin skin;
    private Texture backgroundTexture;
    private Image backgroundImage;
    private Table table;
    private TextButton startButton;
    private TextButton loadButton;
    private TextButton settingsButton;
    private TextButton exitButton;
    private Label startButtonLabel;
    private Label loadButtonLabel;
    private Label settingsButtonLabel;
    private Label exitButtonLabel;

    /**
     * Costruttore della vista del menu.
     * Inizializza gli attori UI (pulsanti) e li organizza in una tabella per la disposizione.
     *
     * @param viewport La vista a cui associare lo stage.
     */
    public MenuView(Viewport viewport) {
        stage = new Stage(viewport);
        initVisual();
    }

    @Override
    public void initVisual() {
        FreeTypeFontGenerator generator = new FreeTypeFontGenerator(Gdx.files.internal("ui/font.ttf"));
        FreeTypeFontGenerator.FreeTypeFontParameter settings = new FreeTypeFontGenerator.FreeTypeFontParameter();
        settings.size = 20;
        BitmapFont font = generator.generateFont(settings);
        Label.LabelStyle style = new Label.LabelStyle();
        style.font = font;

        skin = new Skin(Gdx.files.internal("ui/uiskin.json"));
        backgroundTexture = new Texture(Gdx.files.internal("images/background3.png"));
        backgroundImage = new Image(backgroundTexture);
        backgroundImage.setScaling(Scaling.stretch);
        backgroundImage.setSize(Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
        backgroundImage.setPosition(0, 0);

        table = new Table();
        table.center();
        table.setFillParent(true);

        // Crea i pulsanti e aggiungili alla tabella.
        startButton = new TextButton("", skin);
        loadButton = new TextButton("", skin);
        settingsButton = new TextButton("", skin);
        exitButton = new TextButton("", skin);

        startButtonLabel = new Label("Nuova Partita", style);
        loadButtonLabel = new Label("Carica Partita", style);
        settingsButtonLabel = new Label("Impostazioni", style);
        exitButtonLabel = new Label("Esci", style);

        startButtonLabel.setAlignment(Align.center);
        loadButtonLabel.setAlignment(Align.center);
        settingsButtonLabel.setAlignment(Align.center);
        exitButtonLabel.setAlignment(Align.center);

        startButton.setLabel(startButtonLabel);
        loadButton.setLabel(loadButtonLabel);
        settingsButton.setLabel(settingsButtonLabel);
        exitButton.setLabel(exitButtonLabel);


        // Aggiunge i pulsanti alla tabella con uno spazio tra di loro.
        table.add(startButton).fillX().uniformX().pad(10);
        table.row().pad(10);
        table.add(loadButton).fillX().uniformX().pad(10);
        table.row().pad(10);
        table.add(settingsButton).fillX().uniformX().pad(10);
        table.row().pad(10);
        table.add(exitButton).fillX().uniformX().pad(10);

        // Aggiunge la tabella allo stage per la visualizzazione.
        stage.addActor(backgroundImage);
        stage.addActor(table);
    }

    public void render(float delta) {
        Gdx.gl.glClearColor(0, 0, 0, 1);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        stage.act(delta);
        stage.draw();
    }

    public void dispose() {
        stage.dispose();
    }

    public Stage getStage() {
        return stage;
    }

    public TextButton getStartButton() {
        return startButton;
    }
    public TextButton getLoadButton() {
        return loadButton;
    }
    public TextButton getSettingsButton() {
        return settingsButton;
    }
    public TextButton getExitButton() {
        return exitButton;
    }
}
