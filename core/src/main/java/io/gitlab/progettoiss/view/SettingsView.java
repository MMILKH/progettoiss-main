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
 * Classe {@code SettingsView}. Fornisce la UI per la schermata delle impostazioni del gioco, gestendo la configurazione di
 * fullscreen, V-Sync e volume.
 * Implementa il Pattern Factory Method per la creazione e gestione degli elementi grafici.
 */
public class SettingsView implements ScreenView{
    private Stage stage;
    private Skin skin;
    private Table table;
    private TextButton windowButton;
    private TextButton vsyncButton;
    private TextButton returnButton;
    private Slider muteSlider;
    private TextButton muteButton;
    private TextButton maxVolumeButton;
    private Texture backgroundTexture;
    private Image backgroundImage;
    private Label windowButtonLabel;
    private Label vsyncButtonLabel;
    private Label returnButtonLabel;
    private Label muteButtonLabel;
    private Label maxVolumeButtonLabel;

    /**
     * Costruttore della vista delle impostazioni del gioco.
     * Inizializza gli attori UI (pulsanti, slider) e li organizza per il layout.
     *
     * @param viewport La vista a cui associare lo stage.
     */
    public SettingsView(Viewport viewport) {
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

        backgroundTexture = new Texture(Gdx.files.internal("images/background3.png"));
        backgroundImage = new Image(backgroundTexture);
        backgroundImage.setScaling(Scaling.stretch);
        backgroundImage.setSize(Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
        backgroundImage.setPosition(0, 0);

        Texture t1 = new Texture(Gdx.files.internal("images/maxVolume.png"));
        Image volumeUP = new Image(t1);

        Texture t2 = new Texture(Gdx.files.internal("images/mute.png"));
        Image volumeGIU = new Image(t2);

        table = new Table();
        table.center();
        table.setFillParent(true);
        skin = new Skin(Gdx.files.internal("ui/uiskin.json"));

        windowButton = new TextButton("", skin);
        vsyncButton = new TextButton("", skin);
        returnButton = new TextButton("", skin);
        muteButton = new TextButton("", skin);
        maxVolumeButton = new TextButton("", skin);

        windowButtonLabel = new Label("Schermo intero/Finestra", style);
        vsyncButtonLabel = new Label("", style);
        returnButtonLabel = new Label("Indietro", style);
        muteButtonLabel = new Label("Min", style);
        maxVolumeButtonLabel = new Label("Max", style);

        windowButtonLabel.setAlignment(Align.center);
        vsyncButtonLabel.setAlignment(Align.center);
        returnButtonLabel.setAlignment(Align.center);
        muteButtonLabel.setAlignment(Align.center);
        maxVolumeButtonLabel.setAlignment(Align.center);

        windowButton.setLabel(windowButtonLabel);
        vsyncButton.setLabel(vsyncButtonLabel);
        returnButton.setLabel(returnButtonLabel);
        muteButton.setLabel(muteButtonLabel);
        maxVolumeButton.setLabel(maxVolumeButtonLabel);

        muteSlider = new Slider(0f, 1f, 0.01f, false, skin);
        Table sliderRow = new Table();
        sliderRow.add(volumeGIU).width(30).height(30).padRight(10);
        sliderRow.add(muteSlider).fillX().uniformX().pad(10);
        sliderRow.add(volumeUP).width(30).height(30).padLeft(10);

        table.add(windowButton).fillX().uniformX().pad(10);
        table.row().pad(10);
        table.add(vsyncButton).fillX().uniformX().pad(10);
        table.row().pad(10);
        table.add(sliderRow).fillX().uniformX().pad(10);
        table.row().pad(10);
        table.add(returnButton).fillX().uniformX().pad(10);

        stage.addActor(backgroundImage);
        stage.addActor(table);
    }

    /**
     * Metodo per alternare il testo e il colore del pulsante V-Sync in base allo stato di esso.
     */
    public void toggleVSyncButton(boolean vsync) {
        if(vsync) {
            vsyncButton.setText("V-Sync OFF");
            vsyncButton.setColor(255, 0, 0 , 1);
        }
        else {
            vsyncButton.setText("V-Sync ON");
            vsyncButton.setColor(255, 255, 0 , 1);
        }
    }

    /**
     * Metodo per aggiornare visivamente lo slider ad ogni incremento o decremento
     *
     * @param value il valore con cui viene aggiornalo lo slider
     */
    public void setMuteSliderValue(float value) {
        muteSlider.setValue(value);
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

    public Stage getStage() { return stage; }
    public TextButton getWindowButton() { return windowButton; }
    public TextButton getReturnButton() { return returnButton; }
    public TextButton getMaxVolumeButton() { return maxVolumeButton; }
    public TextButton getMuteButton() { return muteButton; }
    public Slider getMuteSlider() { return muteSlider; }
    public Image getBackgroundImage() { return backgroundImage; }
    public TextButton getVSyncButton(boolean vsync) {
        if(vsync) {
            vsyncButton.setText("V-Sync ON");
            vsyncButton.setColor(255, 255, 0 , 1);
        }
        else {
            vsyncButton.setText("V-Sync OFF");
            vsyncButton.setColor(255, 0, 0 , 1);
        }
        return vsyncButton;
    }
}
