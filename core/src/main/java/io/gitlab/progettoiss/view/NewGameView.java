package io.gitlab.progettoiss.view;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.freetype.FreeTypeFontGenerator;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextField;
import com.badlogic.gdx.utils.viewport.Viewport;

/**
 * La classe {@code NewGameView} rappresenta la vista per la creazione di una nuova partita.
 * Gestisce la UI per l'inserimento del nome del giocatore e la sequenza introduttiva del tutorial.
 * Implementa il Pattern Factory Method per la creazione e gestione degli elementi grafici.
 */
public class NewGameView implements ScreenView {
    private Stage stage;
    private Skin skin;

    // INPUT NOME PLAYER
    private Table inputTable;
    private Label inputLabel;
    private TextField inputTextField;

    // INTRO TUTORIAL
    private Table introTextTable;
    private Label introTextLabel;
    private Label awaitMessage;

    /**
     * Costruttore per la creazione della vista della nuova partita.
     * Inizializza gli attori UI, comprese etichette, campi di testo e tabelle, e li organizza nel layout.
     *
     * @param viewport La vista a cui associare lo stage.
     */
    public NewGameView(Viewport viewport) {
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

        // INPUT NOME PLAYER
        inputLabel = new Label("Come ti chiami?", style);
        inputLabel.setFontScale(2f);

        inputTextField = new TextField("", skin);
        inputTextField.setMessageText("Inserisci qui il tuo nome...");
        inputTextField.setMaxLength(20);

        inputTable = new Table();
        inputTable.setFillParent(true);
        inputTable.center().padBottom(60);

        // INTRO TUTORIAL
        introTextLabel = new Label("Sembrava tutto come sempre......\nSveglia, colazione e pronti ad andare a lavoro nell'edificio più alto della citta'......\nEppure oggi, per me, cambiera' tutto.\n\n\nUsa WASD per muoverti.\nPremi [E] per interaggire con l'ambiente, gli NPC ed aprire le porte.", style);
        introTextLabel.setWrap(true);

        introTextTable = new Table();
        introTextTable.setFillParent(true);
        introTextTable.setVisible(false);
        introTextTable.setWidth((float) Gdx.graphics.getWidth() /2);
        introTextTable.setHeight((float) Gdx.graphics.getHeight() /2);
        introTextTable.center();

        awaitMessage = new Label("Premi INVIO per continuare...", style);

        inputTable.add(inputLabel).row();
        inputTable.add(inputTextField);

        // PREPARAZIONE STAGE
        introTextTable.add(introTextLabel).width(Gdx.graphics.getWidth() - (float) Gdx.graphics.getWidth() / 2).height(Gdx.graphics.getHeight() - (float) Gdx.graphics.getHeight() / 2).row();
        introTextTable.add(awaitMessage);

        stage.addActor(inputTable);
        stage.addActor(introTextTable);
    }

    @Override
    public void render(float delta) {
        Gdx.gl.glClearColor(0, 0, 0, 1);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        stage.act(delta);
        stage.draw();
    }

    @Override
    public void dispose() {
        stage.dispose();
    }

    public Stage getStage() { return stage; }
    public TextField getTextField() { return inputTextField; }
    public Table getInputTable() { return inputTable; }
    public Table getIntroTextTable() { return introTextTable; }
    public Label getAwaitMessage() { return awaitMessage; }
}
