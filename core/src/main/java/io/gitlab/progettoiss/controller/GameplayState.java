package io.gitlab.progettoiss.controller;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.maps.MapLayer;
import com.badlogic.gdx.maps.MapObject;
import com.badlogic.gdx.maps.objects.RectangleMapObject;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.utils.viewport.Viewport;
import io.gitlab.progettoiss.model.Dialogues;
import io.gitlab.progettoiss.model.Items;
import io.gitlab.progettoiss.model.Uroboro;
import io.gitlab.progettoiss.model.entities.Item;
import io.gitlab.progettoiss.model.entities.Player;
import io.gitlab.progettoiss.view.GameplayView;
import io.gitlab.progettoiss.view.ScreenViewFactory;

import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/**
 * La classe {@code GameplayState} gestisce la schermata di gameplay, le interazioni tra il Player, l'ambiente e i personaggi.
 * Utilizza la UI fornita da {@link GameplayView}.
 * Utilizza il pattern di progettazione State per la gestione dello stato di gioco.
 */
public class GameplayState extends ScreenState {
    private final float WORLD_WIDTH = 32.64f;
    private final float WORLD_HEIGHT = 18.36f;
    private GameplayView view;
    private MapManager mapManager;
    private OrthographicCamera camera;
    private Viewport viewport;
    private Player player;
    Iterator<String> iterator;
    private boolean isDialogo = false;
    private boolean isDiario = false;

    /**
     * Costruttore per caricare una nuova partita.
     *
     * @param controller Il controller che gestisce gli stati di gioco.
     * @param game L'oggetto di gioco.
     * @param mapManager Il gestore delle mappe di gioco.
     */
    public GameplayState(ScreenController controller, Uroboro game, MapManager mapManager) {
        super(controller, game);
        this.view = (GameplayView) ScreenViewFactory.createView("Gameplay");
        this.mapManager = mapManager;
        this.camera = new OrthographicCamera();
        this.camera.setToOrtho(false, 10, 10);
        this.player = loadPlayer();
        configureSlider();
    }

    /**
     * Costruttore per caricare una partita con una posizione specifica.
     *
     * @param controller Il controller che gestisce gli stati di gioco.
     * @param game L'oggetto di gioco.
     * @param mapManager Il gestore delle mappe di gioco.
     * @param pos La posizione specifica del player.
     */
    public GameplayState(ScreenController controller, Uroboro game, MapManager mapManager, float[] pos) {
        super(controller, game);
        this.view = (GameplayView) ScreenViewFactory.createView("Gameplay");
        this.mapManager = mapManager;
        this.camera = new OrthographicCamera();
        this.camera.setToOrtho(false, 10, 10);
        this.player = loadPlayer(pos);
        configureSlider();
    }

    /**
     * Configura lo slider per il volume audio al momento della creazione, applicando il volume scelto dal giocatore.
     * Simile all'istanza presente in SettingsState
     */
    public void configureSlider() {
        view.getAudioSlider().setValue(game.saveManager.getVolume());
    }

    public void configureListeners() {
        // GUI
        view.getSaveButton().addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) { game.saveManager.saveMap(mapManager.getCurrentMapName(), player.getPosition()); }
        });
        view.getCloseButton().addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                game.audioManager.stopQueuePlay(Gdx.audio.newMusic(Gdx.files.internal("sound/ost/ostMenu.mp3")), true);
                game.controller.setState(new MenuState(game.controller, game));
                game.controller.changeState();
            }
        });
        view.getExitButton().addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) { Gdx.app.exit(); }
        });
        view.getAudioSlider().addListener(new ChangeListener() {
            @Override
            public void changed(ChangeListener.ChangeEvent event, Actor actor) {
                game.saveManager.saveVolume(view.getAudioSlider().getValue());
                game.audioManager.setVolume(view.getAudioSlider().getValue());
            }
        });

        // INTERACTION
        view.getAvantiButton().addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                String nome = String.valueOf(view.getInteractWindowTitle().getText());
                boolean fine = nome.equals("VERITA'");
                if (iterator.hasNext()) {
                    game.audioManager.randomPlay(Gdx.audio.newMusic(Gdx.files.internal("sound/audio/dialogue.mp3")));
                    String next = Utils.replaceNome(game, iterator.next());
                    if (!iterator.hasNext() && !fine) { view.getAvantiButton().setVisible(false); }
                    view.getInteractWindowText().setText(next);
                }
                else {
                    if(fine) {Gdx.app.exit();}
                    else { exitInterazione(); }
                }
            }
        });
        view.getChiudiButton().addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) { exitInterazione(); }
        });

        // DIARIO DI BORDO
        view.getDiarioChiudiButton().addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) { closeDiario();  }
        });
    }

    /**
     * Carica il giocatore, determinando la posizione iniziale del giocatore nella mappa.
     *
     * @return L'istanza del giocatore caricato.
     */
    public Player loadPlayer() {
        Vector2 playerStart = findPlayerStart();
        player = Player.getInstance(playerStart.x, playerStart.y);
        player.setInventario(game.saveManager.getItems());
        return player;
    }

    /**
     * Carica il giocatore con una posizione specifica.
     *
     * @param pos La posizione iniziale del giocatore.
     * @return L'istanza del giocatore caricato.
     */
    public Player loadPlayer(float[] pos) {
        Vector2 playerStart = new Vector2(pos[0], pos[1]);
        player = Player.getInstance(playerStart.x, playerStart.y);
        player.setInventario(game.saveManager.getItems());
        return player;
    }

    /**
     * Trova la posizione iniziale del giocatore nella mappa.
     * Recupera le posizioni di spawn dalla mappa.
     *
     * @return Le coordinate iniziali del giocatore.
     */
    private Vector2 findPlayerStart() {
        MapLayer objectLayer = mapManager.getCurrentMap().getLayers().get("player");
        for (MapObject object : objectLayer.getObjects()) {
            if (object.getName() != null && object.getName().equals("player")) {
                Rectangle rect = ((RectangleMapObject) object).getRectangle();
                return new Vector2(rect.x / 16f, rect.y / 16f);
            }
        }
        return new Vector2(0, 0);
    }

    /**
     * Gestisce tutte le transizioni generiche per il passaggio da una mappa all'altra.
     * Se il giocatore entra in una zona di transizione, il metodo controlla se può accedere alla nuova mappa
     * e la carica, impostando il punto di spawn e applicando eventuali effetti audio.
     */
    private void handleTransition() {
        Rectangle playerBounds = player.getPlayerBounds();
        MapObject transition = mapManager.checkTransition(playerBounds);
        if (transition != null) {
            // Recupera attributi della transizione
            String targetMap = (String) transition.getProperties().get("targetMap");
            Float spawnX = (Float) transition.getProperties().get("spawnX");
            Float spawnY = (Float) transition.getProperties().get("spawnY");
            String richiesto = (String) transition.getProperties().get("richiesto");
            // Se il player ha il flag per accedere alla mappa in questione allora esegue il controllo
            List<String> flag = Arrays.asList(game.saveManager.getFlagsParsed());
            if (richiesto==null || flag.contains(richiesto)) {
                if (richiesto!=null && richiesto.equals("7finale")) { mapSwitch(targetMap, spawnX, spawnY, 255,2f, 2f); }
                else {
                    mapSwitch(targetMap, spawnX, spawnY, 0,0.15f, 0.2f);
                    game.audioManager.randomPlay(Gdx.audio.newMusic(Gdx.files.internal("sound/audio/doorOpen.mp3")));
                }
            }
            else if (!targetMap.equals("Fine")) {
                // Istanza con riuso parziale della logica di handleInteraction
                startInterazione();
                iterator = List.of("Sembra che proprio che mi manca qualcosa per entrare qui...ma cosa?...").iterator();
                view.getInteractWindowTitle().setText("ACCESSO NEGATO");
                view.getInteractWindowText().setText(iterator.next());
                if(!iterator.hasNext()) { view.getAvantiButton().setVisible(false); }
            }
        }
    }

    /**
     * Gestisce l'apertura delle finestre di dialogo in caso di interazione.
     * Verifica se il giocatore può interagire quindi avvia il dialogo appropriato.
     * Durante il dialogo, vengono aggiornati gli oggetti in inventario e le flag.
     * Presente un controllo hard coded per i dialoghi di Jeremy.
     */
    private void handleInteraction() {
        Rectangle playerBounds = player.getPlayerBounds();
        MapObject interaction = mapManager.checkInteraction(playerBounds);
        if (interaction != null && !((boolean) interaction.getProperties().get("visto")) ||
            (interaction != null && interaction.getProperties().get("nome").equals("npc")) ||
            (interaction != null && interaction.getProperties().get("nome").equals("jeremy"))) {
            // Recupera attributi dell'interazione
            String dialogo = (String) interaction.getProperties().get("nome");
            // Controllo hardcoded per il dialogo di Jeremy (limitazioni delle flag lato mappa)
            List<Item> items = player.getInventario();
            List<String> flags = Arrays.asList(game.saveManager.getFlagsParsed());
            if (dialogo.equals("jeremy")) {
                if (items.stream().anyMatch(item -> "nebbia".equals(item.getId()))) {
                    dialogo = dialogo.concat("5");
                } else if (items.stream().anyMatch(item -> "foto3".equals(item.getId()))) {
                    player.addItem(Items.itemMap.get("nebbia"));
                    game.saveManager.addItem(Items.itemMap.get("nebbia").getId());
                    dialogo = dialogo.concat("4");
                    if (!flags.contains("7finale")) { game.saveManager.addFlag("7finale"); }
                }
                else if (items.stream().anyMatch(item -> "foto2".equals(item.getId()))) {
                    dialogo = dialogo.concat("3");
                    if (!flags.contains("5foto3")) { game.saveManager.addFlag("5foto3"); }
                }
                else if (items.stream().anyMatch(item -> "foto1".equals(item.getId()))) {
                    dialogo = dialogo.concat("2");
                    if (!flags.contains("3foto2")) { game.saveManager.addFlag("3foto2"); }
                }
                else if (items.stream().anyMatch(item -> "diario".equals(item.getId()))) {
                    dialogo = dialogo.concat("1");
                    if (!flags.contains("1foto1")) { game.saveManager.addFlag("1foto1"); }
                }
                else if (items.stream().noneMatch(item -> "diario".equals(item.getId()))) {
                    player.addItem(Items.itemMap.get("diario"));
                    game.saveManager.addItem(Items.itemMap.get("diario").getId());
                    game.saveManager.addFlag("0diario");
                    dialogo = dialogo.concat("0");
                }
            }
            // Memorizza le informazioni del dialogo nel diario di bordo
            if ( interaction.getProperties().get("flag") != null) { game.saveManager.addFlag((String) interaction.getProperties().get("flag")); }
            startInterazione();
            // Preleva dal dizionario dei dialoghi il dialogo corrispondente al valore della proprietà e lo attribuisce al campo testuale tramite iterator
            iterator = Arrays.asList(Dialogues.dialogueTextMap.get(dialogo)).iterator();
            String titolo = Dialogues.dialogueTitleMap.get(dialogo);
            view.getInteractWindowTitle().setText(titolo);
            view.getInteractWindowText().setText(Utils.replaceNome(game, iterator.next()));
            if(!iterator.hasNext() && !titolo.equals("VERITA'")) { view.getAvantiButton().setVisible(false); }
            if (titolo.equals("VERITA'")) { view.getChiudiButton().setVisible(false); }
        }
    }

    /**
     * Gestisce il pickup degli item sulla mappa. Quando il giocatore raccoglie un oggetto,
     * il metodo lo aggiunge all'inventario e riproduce l'effetto sonoro.
     * Vengono anche aggiornate le informazioni nel salvataggio e nascosto l'indizio visivo se attivato.
     */
    private void handlePickup() {
        Rectangle playerBounds = player.getPlayerBounds();
        MapObject itemPick = mapManager.checkPickup(playerBounds);
        MapObject interactionItemPick = mapManager.checkInteraction(playerBounds);
        // Controlla se ha effettivamente raccolto un item
        if (itemPick != null && interactionItemPick != null) {
            if (!((boolean) itemPick.getProperties().get("raccolto"))) {
                // Recupera l'item ottenuto
                Item item = Items.itemMap.get((String) itemPick.getProperties().get("nome"));
                // Aggiunge l'item all'inventario e lo memorizza
                player.addItem(item);
                player.triggerPickup();
                game.saveManager.addItem(item.getId());
                game.audioManager.randomPlayStopping(Gdx.audio.newMusic(Gdx.files.internal("sound/audio/itemPickUp.mp3")));
                itemPick.getProperties().put("raccolto", true);
                // Memorizza di avere visto il dialogo legato all'evento presa item
                interactionItemPick.getProperties().put("visto", true);
                // Nasconde l'hint visivo dal layer della mappa
                if(mapManager.getCurrentMap().getLayers().get("oggetti")!=null) {
                    mapManager.getCurrentMap().getLayers().get("oggetti").setVisible(false);
                    game.mapManager.setItemCollected(true);
                }
            }
        }
    }

    /**
     * Gestisce il passaggio da una mappa all'altra, gestendo le animazioni di transizione
     * e aggiornando la posizione del giocatore nella nuova mappa.
     *
     * @param targetMap La mappa di destinazione.
     * @param spawnX La coordinata X di spawn del giocatore nella nuova mappa.
     * @param spawnY La coordinata Y di spawn del giocatore nella nuova mappa.
     * @param color Il colore del layer oscurante. Nero per le transizioni generiche, Bianco per quella finale.
     * @param durata La durata della transizione.
     * @param rimane Il tempo per cui il fondo oscura la vista prima della transizione completa.
     */
    public void mapSwitch(String targetMap, Float spawnX, Float spawnY, float color, float durata, float rimane) {
        if (targetMap != null && spawnX != null && spawnY != null) {
            final boolean[] checkFine = new boolean[1];
            view.setSfondoOscurato(new Image(view.getSkin().newDrawable("white", new Color(color, color, color,1f))));
            view.getSfondoOscurato().setSize(Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
            view.getGuiStage().addActor(view.getSfondoOscurato());
            view.getSfondoOscurato().addAction(Actions.sequence(
                Actions.run(() -> {
                    String mappa = "maps/mappa" + targetMap + "/" + targetMap + ".tmx";
                    mapManager.loadMap(mappa, Arrays.asList(game.saveManager.getItemParsed()));
                    player.setPosition(spawnX, spawnY);
                    player.setFreeze(true);
                    game.saveManager.saveMap(mappa, new Vector2(spawnX, spawnY));
                    if (mappa.equals("maps/mappaFine/Fine.tmx")) {
                        game.audioManager.stop();
                        game.audioManager.randomPlayStopping(Gdx.audio.newMusic(Gdx.files.internal("sound/audio/end.mp3")));
                        checkFine[0] = true;
                    }
                    else { checkFine[0] = false; }
                }),
                Actions.delay(rimane),
                Actions.fadeOut(durata),
                Actions.run(() -> {
                    view.getSfondoOscurato().setVisible(false);
                    player.setFreeze(false);
                    view.getSfondoOscurato().getColor().a = 0.7f;
                    if (checkFine[0]) {
                        game.audioManager.queue(Gdx.audio.newMusic(Gdx.files.internal("sound/ost/ostFine.mp3")));
                        game.audioManager.play(true);
                        view.setSfondoOscurato(new Image(view.getSkin().newDrawable("white", new Color(0, 0, 0,0.7f))));
                        Gdx.input.setInputProcessor(view.getGuiStage());
                    }
                })
            ));
        }
    }

    /**
     * Apre la finestra di dialogo quando il giocatore interagisce.
     * Riproduce l'effetto sonoro di apertura del dialogo e impedisce ulteriori movimenti del giocatore.
     */
    public void startInterazione() {
        isDialogo = true;
        game.audioManager.randomPlay(Gdx.audio.newMusic(Gdx.files.internal("sound/audio/dialogue.mp3")));
        view.getSfondoOscurato().setVisible(true);
        view.getInteractWindow().setVisible(true);
        view.getAvantiButton().setVisible(true);
        player.setFreeze(true);
        Gdx.input.setInputProcessor(view.getInteractStage());
    }

    /**
     * Chiude la finestra di dialogo, ripristinando la possibilità per il giocatore di muoversi.
     */
    public void exitInterazione() {
        isDialogo = false;
        game.audioManager.randomPlay(Gdx.audio.newMusic(Gdx.files.internal("sound/audio/dialogueEnd.mp3")));
        view.getSfondoOscurato().setVisible(false);
        view.getInteractWindow().setVisible(false);
        view.getInteractWindowText().setText("");
        player.setFreeze(false);
        Gdx.input.setInputProcessor(view.getGuiStage());
    }

    /**
     * Apre il diario di bordo controllando se il giocatore lo possiede.
     * Delega il listing dei 2 menù a 2 funzioni specifiche
     */
    private void openDiario() {
        isDiario = true;
        List<Item> items = player.getInventario();
        for (Item item : items) {
            // Se il player possiede il diario, rende visibile il diario ed oscura il resto del gioco
            if (item.getId().equals("diario")) {
                game.audioManager.randomPlay(Gdx.audio.newMusic(Gdx.files.internal("sound/audio/diarioOpen.mp3")));
                view.getSfondoOscurato().setVisible(true);
                view.getDiarioWindow().setVisible(true);
                player.setFreeze(true);
                view.getDiarioStage().setKeyboardFocus(view.getDiarioEntriesPanel());
                Gdx.input.setInputProcessor(view.getDiarioStage());
                view.getDiarioStage().setScrollFocus(view.getDiarioEntriesPanel());
                // Funzioni apposite per mostrare le entry del diario e l'inventario
                diarioLister();
                inventoryLister();
            }
        }
    }

    /**
     * Chiude il diario di bordo, ripristinando la possibilità per il giocatore di muoversi.
     */
    private void closeDiario() {
        isDiario = false;
        game.audioManager.randomPlay(Gdx.audio.newMusic(Gdx.files.internal("sound/audio/diarioClose.mp3")));
        view.getSfondoOscurato().setVisible(false);
        view.getDiarioWindow().setVisible(false);
        player.setFreeze(false);
        Gdx.input.setInputProcessor(view.getGuiStage());
        player.triggerReadDiary();
    }

    /**
     * Visualizza tutte le voci del diario di bordo del giocatore.
     * Le voci sono basate sulle flag salvate e vengono mostrate una per una.
     */
    private void diarioLister() {
        view.getDiarioEntriesText().setText("");
        List<String> flags = Arrays.asList(game.saveManager.getFlagsParsed());
        // Se il player non ha nessuna entry da visualizzare allora lo rende vuoto, altrimenti aggiunge riga per riga l'entry corrispondente nella mappa
        if (flags.isEmpty()) { view.getDiarioEntriesText().setText(""); }
        else {
            flags.sort(Comparator.naturalOrder());
            for (String flag : flags) { view.getDiarioEntriesText().setText(view.getDiarioEntriesText().getText()+Dialogues.entryDiarioMap.get(flag)+"\n"); }
        }
    }

    /**
     * Visualizza l'inventario del giocatore nel diario di bordo.
     * Elenca gli oggetti che il giocatore ha raccolto durante il gioco.
     */
    private void inventoryLister() {
        view.getDiarioInventoryLabel().setText("Inventario\n\n");
        List<Item> items = player.getInventario();
        if (items != null) {
            // Per ogni item aggiunga una riga con il nome dalla corrispettiva mappa
            for (Item item : items) { view.getDiarioInventoryLabel().setText(view.getDiarioInventoryLabel().getText()+"- "+Items.itemMap.get(item.getId()).getNome()+"\n"); }
        }
        else { view.getDiarioInventoryLabel().setText(view.getDiarioInventoryLabel().getText()+"\nVUOTO"); }
    }

    @Override
    public void show() {
        viewport = new FitViewport(WORLD_WIDTH, WORLD_HEIGHT, camera);
        viewport.apply();

        camera.setToOrtho(false, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
        player.loadPlayerSprites();
    }

    /**
     * Renderizza gli elementi del gioco, inclusi il giocatore, la mappa, gli stadi dell'interfaccia grafica
     * e gestisce gli input dell'utente.
     *
     * Questo metodo viene chiamato ogni frame per aggiornare la scena di gioco. Gestisce le interazioni
     * con il giocatore, l'aggiornamento della posizione della camera, l'input dell'utente per le azioni
     * di interazione, diario e raccolta, e il rendering degli elementi visivi come la mappa, il giocatore.
     *
     * @param delta Il tempo trascorso dall'ultimo frame, utilizzato per il calcolo delle animazioni e
     *              aggiornamenti a tempo variabile.
     */
    @Override
    public void render(float delta) {
        view.render(delta);

        camera.position.set(player.getPosition().x, player.getPosition().y, 0);
        camera.update();

        if (Gdx.input.isKeyJustPressed(Input.Keys.E)) {
            handleTransition();
            if (!isDialogo) { handleInteraction(); }
            handlePickup();
        }

        if (Gdx.input.isKeyJustPressed(Input.Keys.I)) {
            if (!isDiario && !isDialogo) { openDiario(); }
        }

        player.update(mapManager.getCollisionRectangles());

        mapManager.renderBackgroundLayers(camera);

        view.getBatch().setProjectionMatrix(camera.combined);
        view.getBatch().begin();
        player.render(view.getBatch());
        view.getBatch().end();

        mapManager.renderForegroundLayer(camera);

        view.getGuiStage().act(delta);
        view.getGuiStage().draw();

        view.getInteractStage().act(delta);
        view.getInteractStage().draw();

        view.getDiarioStage().act(delta);
        view.getDiarioStage().draw();
    }

    /**
     * Ridimensiona la viewport e aggiorna la posizione della telecamera quando la finestra viene ridimensionata.
     *
     * @param width La nuova larghezza della finestra.
     * @param height La nuova altezza della finestra.
     */
    @Override
    public void resize(int width, int height) {
        viewport.update(width, height, true);
        camera.position.set(player.getPosition().x, player.getPosition().y, 0);
    }

    @Override
    public void hide() {
        dispose();
    }

    /**
     * Libera le risorse utilizzate dalla mappa, dal giocatore e dalla vista.
     * Assicura la corretta eliminazione dell'istanza del giocatore e del mapManager per le loro implementazioni Singleton.
     */
    @Override
    public void dispose() {
        mapManager.dispose();
        player.killPlayer();
        view.dispose();
    }
}
