package io.gitlab.progettoiss.view;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.freetype.FreeTypeFontGenerator;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.*;
import com.badlogic.gdx.utils.Align;
import com.badlogic.gdx.utils.viewport.Viewport;

/**
 * La classe {@code GameplayView} implementa la View per lo stato di gameplay nel gioco.
 * Fornisce la UI per lo State GameplayState. Istanzia GUI, finestra di dialogo e diario di bordo
 * Implementa il Pattern Factory Method per la creazione e gestione degli elementi grafici.
 */
public class GameplayView implements ScreenView {
    private SpriteBatch batch;
    private Image sfondoOscurato;

    // GUI
    private Stage guiStage;
    private Skin skin;
    private TextButton saveButton;
    private TextButton closeButton;
    private TextButton exitButton;
    private Label saveButtonLabel;
    private Label audioSliderLabel;
    private Label closeButtonLabel;
    private Label exitButtonLabel;
    private Slider audioSlider;
    private Table guiTable;

    // INTERAZIONE
    private Stage interactStage;
    private TextButton chiudiButton;
    private TextButton avantiButton;
    private Label chiudiButtonLabel;
    private Label avantiButtonLabel;
    private Table interactButtonTable;
    private Table interactTable;
    private Window interactWindow;
    private Label interactWindowText;
    private Label interactWindowTitle;


    // DIARIO DI BORDO
    private Stage diarioStage;
    private Label diarioWindowTitle;
    private TextButton diarioChiudiButton;
    private Label diarioChiudiButtonLabel;
    private ScrollPane diarioEntriesPanel;
    private Label diarioEntriesText;
    private Label diarioInventoryLabel;
    private Table diarioTable;
    private Window diarioWindow;


    /**
     * Costruttore della classe GameplayView.
     * Crea le scene per la GUI, le interazioni e il diario di bordo.
     *
     * @param viewport La viewport per la visualizzazione della UI.
     */
    public GameplayView(Viewport viewport) {
        guiStage = new Stage(viewport);
        interactStage = new Stage(viewport);
        diarioStage = new Stage(viewport);
        batch = new SpriteBatch();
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

        // Sfondo utilizzato per oscurare lo schermo quando si apre una Window
        sfondoOscurato = new Image(skin.newDrawable("white", new Color(0, 0, 0, 0.7f)));
        sfondoOscurato.setSize(Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
        sfondoOscurato.setVisible(false);

        // GUI
        saveButton = new TextButton("", skin);
        closeButton = new TextButton("", skin);
        exitButton = new TextButton("", skin);

        saveButtonLabel = new Label("Salva", style);
        closeButtonLabel = new Label("Torna al Menu'", style);
        exitButtonLabel = new Label("Esci dal gioco", style);
        audioSliderLabel = new Label("Volume", style);

        saveButton.setLabel(saveButtonLabel);
        closeButton.setLabel(closeButtonLabel);
        exitButton.setLabel(exitButtonLabel);

        audioSlider = new Slider(0, 1f, 0.01f, false , skin);

        guiTable = new Table(skin);
        guiTable.setFillParent(true);
        guiTable.add(saveButton);
        guiTable.add(closeButton);
        guiTable.add(exitButton).padLeft(20).row();
        guiTable.add(audioSliderLabel).padTop(10).padLeft(20);
        guiTable.add(audioSlider).padTop(15).padLeft(10);
        guiTable.top().left().padTop(20);

        guiStage.addActor(guiTable);



        // INTERAZIONI
        avantiButton = new TextButton("", skin);
        chiudiButton = new TextButton("", skin);

        avantiButtonLabel = new Label("Avanti", style);
        chiudiButtonLabel = new Label("Chiudi", style);
        interactWindowTitle = new Label("", style);
        interactWindowText = new Label("", style);

        avantiButton.setLabel(avantiButtonLabel);
        chiudiButton.setLabel(chiudiButtonLabel);

        interactButtonTable = new Table(skin);
        interactButtonTable.add(avantiButton).padRight(15);
        interactButtonTable.add(chiudiButton).padLeft(15);

        interactTable = new Table();
        interactTable.setFillParent(true);
        interactTable.pad(20);
        interactTable.add(interactWindowTitle).expand().top().left().padTop(50).row();
        interactTable.add(interactWindowText).expandX().left().padBottom(20).row();
        interactTable.add(interactButtonTable).expand().top().right().padTop(10).padRight(30);

        interactWindow = new Window("", skin);
        interactWindow.setVisible(false);
        interactWindow.setResizable(false);
        interactWindow.setMovable(false);
        interactWindow.setSize(1200, 250);
        interactWindow.setColor(Color.RED);
        interactWindow.setPosition(
            (Gdx.graphics.getWidth() - interactWindow.getWidth()) / 2,
            ((Gdx.graphics.getHeight() - interactWindow.getHeight()) / 2) - 200
        );
        interactWindow.add(interactTable).expand().fill();

        // Nota: lo sfondoOscurato va messo prima della finestra di dialogo e del diario di bordo, così da restare sotto a queste quando esse vengono chiamate
        //interactStage.addActor(sfondoOscurato);

        interactStage.addActor(interactWindow);



        // DIARIO DI BORDO
        diarioChiudiButton = new TextButton("", skin);

        diarioChiudiButtonLabel = new Label("Chiudi", style);
        diarioWindowTitle = new Label("Diario di Bordo", style);

        diarioChiudiButton.setLabel(diarioChiudiButtonLabel);

        diarioEntriesText = new Label("", style);
        diarioEntriesText.setWrap(true);
        diarioEntriesText.setAlignment(Align.topLeft);

        diarioEntriesPanel = new ScrollPane(diarioEntriesText, skin);
        diarioEntriesPanel.setScrollingDisabled(true, false);
        diarioEntriesPanel.setFadeScrollBars(false);

        diarioTable = new Table();
        diarioTable.setFillParent(true);
        diarioTable.pad(20);
        diarioTable.add(diarioWindowTitle).expand().top().left().padTop(40);
        diarioTable.add(diarioChiudiButton).expand().top().right().padTop(40).padRight(20).row();
        diarioTable.add(diarioEntriesPanel).width(500).height(410).bottom().left();

        diarioInventoryLabel = new Label("", style);

        diarioTable.add(diarioInventoryLabel).expand().top().left().padTop(20);

        diarioWindow = new Window("", skin);
        diarioWindow.setVisible(false);
        diarioWindow.setResizable(false);
        diarioWindow.setMovable(false);
        diarioWindow.setSize(850, 550);
        diarioWindow.setColor(Color.RED);
        diarioWindow.setPosition(
            (Gdx.graphics.getWidth() - diarioWindow.getWidth()) / 2,
            ((Gdx.graphics.getHeight() - diarioWindow.getHeight()) / 2)
        );

        diarioWindow.add(diarioTable).expand().fill();

        diarioStage.addActor(diarioWindow);

        Gdx.input.setInputProcessor(guiStage);
    }

    public void render(float delta) {
        Gdx.gl.glClearColor(0, 0, 0, 1);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);
    }

    public void dispose() {
        guiStage.dispose();
        interactStage.dispose();
        diarioStage.dispose();
    }

    public void setSfondoOscurato(Image newSfondoOscurato) { sfondoOscurato=newSfondoOscurato; }

    // Get non utilizzato poichè presenti 3 Stage differenti
    @Override
    public Stage getStage() { return null; }

    public Skin getSkin() { return skin; }
    public SpriteBatch getBatch() { return batch; }
    public TextButton getSaveButton() { return saveButton; }
    public TextButton getCloseButton() { return closeButton; }
    public TextButton getExitButton() { return exitButton; }
    public Slider getAudioSlider() { return audioSlider; }
    public TextButton getAvantiButton() { return avantiButton; }
    public Label getInteractWindowTitle() { return interactWindowTitle; }
    public Label getInteractWindowText() { return interactWindowText; }
    public TextButton getChiudiButton() { return chiudiButton; }
    public TextButton getDiarioChiudiButton() { return diarioChiudiButton; }
    public Window getInteractWindow() { return interactWindow; }
    public Stage getInteractStage() { return interactStage; }
    public Image getSfondoOscurato() { return sfondoOscurato; }
    public Stage getGuiStage() { return guiStage; }
    public Stage getDiarioStage() { return diarioStage; }
    public Window getDiarioWindow() { return diarioWindow; }
    public ScrollPane getDiarioEntriesPanel() { return diarioEntriesPanel; }
    public Label getDiarioEntriesText() { return diarioEntriesText; }
    public Label getDiarioInventoryLabel() { return diarioInventoryLabel; }
}
