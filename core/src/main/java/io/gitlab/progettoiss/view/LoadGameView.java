package io.gitlab.progettoiss.view;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.freetype.FreeTypeFontGenerator;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;
import com.badlogic.gdx.scenes.scene2d.ui.*;
import com.badlogic.gdx.utils.Scaling;
import com.badlogic.gdx.utils.viewport.Viewport;

/**
 * La classe {@code LoadGameView} implementa la vista per lo stato di caricamento del gioco.
 * Gestisce l'interfaccia utente che permette all'utente di visualizzare, caricare ed liminare un salvataggio da uno slot selezionato.
 * Include i bottoni di navigazione e la finestra di dialogo per la scelta di gestione dello slot.
 * Implementa il Pattern Factory Method per la creazione e gestione degli elementi grafici.
 */
public class LoadGameView implements ScreenView {
    private Stage stage;
    private Skin skin;
    private Table tableBack;
    private Table tableSlot;
    private Label label;
    private Label nomeSlot1;
    private Label nomeSlot2;
    private Label nomeSlot3;
    private TextButton slot1;
    private TextButton slot2;
    private TextButton slot3;
    private TextButton back;
    private TextButton dialogLoadButton;
    private TextButton dialogDeleteButton;
    private TextButton dialogCancelButton;
    private Dialog dialogChoice;
    private Dialog dialogDeny;
    private Texture backgroundTexture;
    private Image backgroundImage;
    private Window window;
    private int selectedSlot;
    private boolean deny;

    /**
     * Costruttore della vista del caricamento dei salvataggi.
     * Inizializza gli attori UI (pulsanti) e li organizza in una tabella per la disposizione.
     *
     * @param viewport La vista a cui associare lo stage.
     */
    public LoadGameView(Viewport viewport) {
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
        label = new Label("Seleziona uno Slot di Salvataggio", style);
        nomeSlot1 = new Label("VUOTO", style);
        nomeSlot2 = new Label("VUOTO", style);
        nomeSlot3 = new Label("VUOTO", style);
        slot1 = new TextButton("SLOT 1", skin);
        slot2 = new TextButton("SLOT 2", skin);
        slot3 = new TextButton("SLOT 3", skin);
        back = new TextButton("Indietro", skin);

        dialogChoice = new Dialog("ATTENZIONE", skin);
        dialogLoadButton = new TextButton("Carica", skin);
        dialogDeleteButton = new TextButton("Elimina", skin);
        dialogCancelButton = new TextButton("Annulla", skin);
        dialogChoice.button(dialogLoadButton);
        dialogChoice.button(dialogDeleteButton);
        dialogChoice.button(dialogCancelButton);
        createDialogWindow(dialogChoice);

        dialogDeny = new Dialog("ATTENZIONE", skin){
            @Override
            protected void result(Object object) {
                deny = false;
                dialogDeny.hide(Actions.fadeOut(0f));
            }
        };
        dialogDeny.button("Indietro", "Indietro");
        createDialogWindow(dialogDeny);

        tableBack = new Table();
        tableBack.setFillParent(true);
        tableBack.top().left();
        tableBack.add(back).pad(20);

        tableSlot = new Table();
        tableSlot.setFillParent(true);
        tableSlot.center();
        tableSlot.add(slot1).padRight(200);
        tableSlot.add(slot2);
        tableSlot.add(slot3).padLeft(200).row();
        tableSlot.add(nomeSlot1).padTop(5).padRight(200);
        tableSlot.add(nomeSlot2).padTop(5);
        tableSlot.add(nomeSlot3).padTop(5).padLeft(200);

        window = new Window("", skin);
        window.setResizable(false);
        window.setMovable(false);
        window.setSize(900, 550);
        window.setPosition(
            (Gdx.graphics.getWidth() - window.getWidth()) / 2,
            ((Gdx.graphics.getHeight() - window.getHeight()) / 2)
        );
        window.add(label).padTop(20).row();
        window.add(tableSlot).expand().fill();

        stage.addActor(backgroundImage);
        stage.addActor(tableBack);
        stage.addActor(window);
    }

    /**
     * Mostra la finestra di dialogo per confermare l'azione di caricamento o eliminazione
     * di uno slot specifico.
     *
     * @param slot Lo slot da gestire (1, 2 o 3).
     * @param taken Indica se lo slot contiene un salvataggio o meno.
     */
    public void showDialog(int slot, boolean taken) {
        dialogChoice.getContentTable().clear();
        dialogDeny.getContentTable().clear();
        if (slot == 1) {
            if (taken) {
                dialogChoice.text("Vuoi caricare lo Slot 1?");
                this.selectedSlot = 1;
            }
            else { errorDialog(dialogDeny); }
        }
        if (slot == 2) {
            if (taken) {
                dialogChoice.text("Vuoi caricare lo Slot 2?");
                this.selectedSlot = 2;
            }
            else { errorDialog(dialogDeny); }
        }
        if (slot == 3) {
            if (taken) {
                dialogChoice.text("Vuoi caricare lo Slot 3?");
                this.selectedSlot = 3;
            }
            else { errorDialog(dialogDeny); }
        }
        if (!deny) { dialogChoice.show(stage, Actions.fadeIn(0f)); }
        resetDialogWindow(dialogChoice);
    }

    /**
     * Crea una finestra di dialogo con impostazioni predefinite per posizione e dimensioni.
     * Utilizzato come inizio reset della visualizzazione grafica.
     *
     * @param dialog La finestra di dialogo da configurare.
     */
    public void createDialogWindow(Dialog dialog) {
        dialog.setMovable(false);
        dialog.getTitleTable().padTop(50);
        dialog.getTitleTable().padLeft(120);
        dialog.getTitleTable().padRight(120);
        dialog.getTitleLabel().setColor(255,0,0,1);
        dialog.getTitleLabel().setFontScale(1.5f);
        resetDialogWindow(dialog);
    }

    /**
     * Reimposta la posizione e la dimensione della finestra di dialogo.
     * Utilizzato come fine reset della visualizzazione grafica.
     *
     * @param dialog La finestra di dialogo da reimpostare.
     */
    public void resetDialogWindow(Dialog dialog) {
        dialog.setSize(480, 270);
        dialog.setPosition((stage.getWidth() - dialog.getWidth()) / 2, (stage.getHeight() - dialog.getHeight()) / 2);
    }

    /**
     * Mostra un messaggio di errore in caso di tentativo di caricare uno slot vuoto.
     * Successivamente resetta la finestra dialog.
     *
     * @param dialog La finestra di dialogo per l'errore.
     */
    public void errorDialog (Dialog dialog) {
        deny = true;
        dialog.text("Impossibile caricare la partita, lo slot e' vuoto");
        dialog.show(stage, Actions.fadeIn(0f));
        resetDialogWindow(dialog);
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
    public TextButton getBackButton() { return back;}
    public TextButton getSlot1Button() { return slot1; }
    public TextButton getSlot2Button() { return slot2; }
    public TextButton getSlot3Button() { return slot3; }
    public Label getNomeSlot1() { return nomeSlot1; }
    public Label getNomeSlot2() { return nomeSlot2; }
    public Label getNomeSlot3() { return nomeSlot3; }
    public TextButton getDialogLoadButton() { return dialogLoadButton; }
    public TextButton getDialogDeleteButton() { return dialogDeleteButton; }
    public TextButton getDialogCancelButton() { return dialogCancelButton; }
    public int getSelectedSlot() { return selectedSlot; }
    public Dialog getDialogChoice() { return dialogChoice; }
}
