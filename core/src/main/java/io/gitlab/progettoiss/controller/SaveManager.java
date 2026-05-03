package io.gitlab.progettoiss.controller;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Graphics;
import com.badlogic.gdx.Preferences;
import com.badlogic.gdx.math.Vector2;
import io.gitlab.progettoiss.model.Items;
import io.gitlab.progettoiss.model.Uroboro;
import io.gitlab.progettoiss.model.entities.Item;

import java.util.ArrayList;
import java.util.List;

/**
 * La classe {@code SaveManager} gestisce tutte le azioni di salvataggio di impostazioni e progressi nel gioco.
 * Utilizza il pattern Singleton per garantire un'unica istanza.
 */
public class SaveManager {
    public static SaveManager instance;
    private Uroboro game;
    private Preferences prefs;
    private int currentSlot;

    public int expectedWindowedWidth = 1280;
    public int expectedWindowedHeight = 720;

    /**
     * Restituisce l'istanza del SaveManager. Crea l'istanza se non esiste.
     *
     * @param game Il riferimento al gioco.
     * @return L'istanza di SaveManager.
     */
    public static SaveManager getInstance(Uroboro game) {
        if (instance == null) {
            instance = new SaveManager(game);
        }
        return instance;
    }

    /**
     * Costruttore del SaveManager.
     * Inizializza il manager delle preferenze e carica le impostazioni di salvataggio.
     *
     * @param game Il riferimento al gioco.
     */
    public SaveManager(Uroboro game) {
        this.game = game;
        this.prefs = Gdx.app.getPreferences(this.game.configpath);
    }

    /**
     * Carica le preferenze e applica le impostazioni grafiche (VSync, modalità fullscreen o finestra).
     */
    public void loadPrefs() {
        boolean vsync = prefs.getBoolean("vsync", false);  // Recupera lo stato VSync
        if (vsync) { Gdx.graphics.setVSync(true); }  // Abilita VSync se configurato
        if (!vsync) { Gdx.graphics.setVSync(false); }  // Disabilita VSync altrimenti

        boolean fullscreen = prefs.getBoolean("fullscreen", true);  // Recupera lo stato full screen
        if (fullscreen) { Gdx.graphics.setFullscreenMode(Gdx.graphics.getDisplayMode()); }  // Imposta a schermo intero
        if (!fullscreen) { Gdx.graphics.setWindowedMode(1280, 720); }  // Imposta a finestra con dimensioni predefinite
    }

    /**
     * Salva il nome nel salvataggio Slot 1.
     *
     * @param name Il nome da salvare nello slot 1.
     */
    public void saveNameSlot1(String name) {
        prefs.putString("SLOT1name", name);  // Salva il nome nel primo slot
        prefs.flush();  // Salva le modifiche
        this.currentSlot = 1;
    }

    /**
     * Salva il nome nel salvataggio Slot 2.
     *
     * @param name Il nome da salvare nello slot 2.
     */
    public void saveNameSlot2(String name) {
        prefs.putString("SLOT2name", name);  // Salva il nome nel secondo slot
        prefs.flush();  // Salva le modifiche
        this.currentSlot = 2;
    }

    /**
     * Salva il nome nel salvataggio Slot 3.
     *
     * @param name Il nome da salvare nello slot 3.
     */
    public void saveNameSlot3(String name) {
        prefs.putString("SLOT3name", name);  // Salva il nome nel terzo slot
        prefs.flush();  // Salva le modifiche
        this.currentSlot = 3;
    }

    /**
     * Imposta lo slot di salvataggio corrente in tutto il SaveManager.
     *
     * @param currentSlot Lo slot da impostare.
     */
    public void setCurrentSlot(int currentSlot) {
        this.currentSlot = currentSlot;
    }

    /**
     * Salva la mappa e la posizione corrente nello Slot corrente.
     *
     * @param map La mappa da salvare.
     * @param pos La posizione da salvare.
     */
    public void saveMap(String map, Vector2 pos) {
        prefs.putString("SLOT"+currentSlot+"map", map);
        prefs.putFloat("SLOT"+currentSlot+"posX", pos.x);
        prefs.putFloat("SLOT"+currentSlot+"posY", pos.y);
        prefs.flush();
    }

    /**
     * Elimina i salvataggi dello Slot 1.
     */
    public void deleteSlot1() {
        prefs.remove("SLOT1name");
        prefs.remove("SLOT1map");
        prefs.remove("SLOT1posX");
        prefs.remove("SLOT1posY");
        prefs.remove("SLOT1inventario");
        prefs.remove("SLOT1flags");
        prefs.flush();
    }

    /**
     * Elimina i salvataggi dello Slot 2.
     */
    public void deleteSlot2() {
        prefs.remove("SLOT2name");
        prefs.remove("SLOT2map");
        prefs.remove("SLOT2posX");
        prefs.remove("SLOT2posY");
        prefs.remove("SLOT2inventario");
        prefs.remove("SLOT2flags");
        prefs.flush();
    }

    /**
     * Elimina i salvataggi dello Slot 3.
     */
    public void deleteSlot3() {
        prefs.remove("SLOT3name");
        prefs.remove("SLOT3map");
        prefs.remove("SLOT3posX");
        prefs.remove("SLOT3posY");
        prefs.remove("SLOT3inventario");
        prefs.remove("SLOT3flags");
        prefs.flush();
    }

    /**
     * Inverte lo stato di VSync.
     */
    public void toggleVSync() {
        boolean vsync = !(prefs.getBoolean("vsync", false));
        Gdx.graphics.setVSync(vsync);
        prefs.putBoolean("vsync", vsync);
        prefs.flush();
    }

    /**
     * Inverte lo stato della modalità fullscreen.
     */
    public void toggleFullscreen() {
        if (Gdx.graphics.isFullscreen()) {
            setWindowed();
            prefs.putBoolean("fullscreen", false);
        } else {
            setFullscreen();
            prefs.putBoolean("fullscreen", true);
        }
        prefs.flush();
    }

    /**
     * Imposta la modalità fullscreen.
     *
     * @return Le dimensioni della modalità fullscreen.
     */
    public int[] setFullscreen() {
        Graphics.DisplayMode mode = Gdx.graphics.getDisplayMode();
        Gdx.graphics.setFullscreenMode(mode);
        return new int[]{mode.width, mode.height};
    }

    /**
     * Imposta la modalità finestra.
     */
    public void setWindowed() {
        Gdx.graphics.setWindowedMode(expectedWindowedWidth, expectedWindowedHeight);
        saveWindowed(expectedWindowedWidth, expectedWindowedHeight);
    }

    /**
     * Salva le dimensioni della finestra.
     *
     * @param width La larghezza della finestra.
     * @param height L'altezza della finestra.
     */
    public void saveWindowed(int width, int height) {
        prefs.putInteger("widthWindowed", width);
        prefs.putInteger("heightWindowed", height);
        prefs.flush();
    }

    /**
     * Salva il volume del gioco.
     *
     * @param volume Il volume da salvare.
     */
    public void saveVolume(float volume) {
        prefs.putFloat("volume", volume);
        prefs.flush();
    }

    /**
     * Salva lo stato di VSync.
     *
     * @param vsync Lo stato di VSync da salvare.
     */
    public void saveVSync(boolean vsync) {
        prefs.putBoolean("vsync", vsync);
        prefs.flush();
    }

    /**
     * Salva lo stato della modalità fullscreen.
     *
     * @param window Lo stato di fullscreen da salvare.
     */
    public void saveFullscreen(boolean window) {
        prefs.putBoolean("fullscreen", window);
        prefs.flush();
    }

    /**
     * Memorizza un Item raccolto.
     *
     * @param item L'item da aggiungere.
     */
    public void addItem(String item) {
        String inventario = prefs.getString("SLOT"+currentSlot+"inventario", "");
        prefs.putString("SLOT"+currentSlot+"inventario", inventario.concat(item+"_"));
        prefs.flush();
    }

    /**
     * Aggiunge un flag per le quest.
     *
     * @param flag Il flag da aggiungere.
     */
    public void addFlag(String flag) {
        String flags = prefs.getString("SLOT"+currentSlot+"flags", "");
        prefs.putString("SLOT"+currentSlot+"flags", flags.concat(flag+"_"));
        prefs.flush();
    }

    /**
     * Recupera le dimensioni della finestra salvate.
     *
     * @return Le dimensioni della finestra.
     */
    public int[] getWindowed() {
        int a = prefs.getInteger("widthWindowed", expectedWindowedWidth);
        int b = prefs.getInteger("heightWindowed", expectedWindowedHeight);
        prefs.flush();
        return new int[]{a, b};
    }

    /**
     * Recupera il volume salvato.
     *
     * @return Il volume salvato.
     */
    public float getVolume() {
        return prefs.getFloat("volume", 1f);
    }

    /**
     * Recupera lo stato del VSync.
     *
     * @return Lo stato del VSync.
     */
    public boolean getVSync() {
        return prefs.getBoolean("vsync", true);
    }

    /**
     * Recupera lo stato di fullscreen.
     *
     * @return Lo stato di fullscreen.
     */
    public boolean getFullscreen() {
        return prefs.getBoolean("fullscreen", true);
    }

    /**
     * Recupera il nome salvato nello Slot corrente.
     *
     * @return Il nome salvato nello Slot corrente.
     */
    public String getName() {
        return prefs.getString("SLOT"+currentSlot+"name", null);
    }

    /**
     * Recupera il nome salvato nello Slot 1.
     *
     * @return Il nome salvato nello Slot 1.
     */
    public String getSLOT1name() {
        return prefs.getString("SLOT1name", null);
    }

    /**
     * Recupera il nome salvato nello Slot 2.
     *
     * @return Il nome salvato nello Slot 2.
     */
    public String getSLOT2name() {
        return prefs.getString("SLOT2name", null);
    }

    /**
     * Recupera il nome salvato nello Slot 3.
     *
     * @return Il nome salvato nello Slot 3.
     */
    public String getSLOT3name() {
        return prefs.getString("SLOT3name", null);
    }

    /**
     * Recupera l'ultima mappa visitata dal giocatore.
     *
     * @return l'ultima mappa visitata dal giocatore.
     */
    public String getMap() {
        return prefs.getString("SLOT"+currentSlot+"map", null);
    }

    /**
     * Recupera la stringa degli Item salvati nello Slot corrente.
     *
     * @return La stringa degli Item salvati.
     */
    public String getItemsString() {
        return prefs.getString("SLOT"+currentSlot+"inventario", null);
    }

    /**
     * Recupera gli Item parsati in un array di String.
     *
     * @return Un array di Item parsati.
     */
    public String[] getItemParsed(){
        String items = getItemsString();
        if (items == null) return new String[0];
        return items.split("_");
    }

    /**
     * Recupera gli Item sotto di una List di Item.
     *
     * @return Un List di tipo Item con gli item del giocatore.
     */
    public List<Item> getItems() {
        String[] parsedItems = getItemParsed();
        if (parsedItems.length == 0) { return new ArrayList<>(); }
        List<Item> itemList = new ArrayList<>();
        for (String key : parsedItems) {
            Item item = Items.itemMap.get(key);
            if (item != null) { itemList.add(item); }
        }
        return itemList;
    }

    /**
     * Elimina gli Item memorizzati.
     */
    public void flushItems() {
        prefs.putString("SLOT"+currentSlot+"inventario","");
        prefs.flush();
    }

    /**
     * Recupera la stringa dei flags memorizzati nello Slot corrente.
     *
     * @return La stringa dei flags memorizzati.
     */
    public String getFlags() {
        return prefs.getString("SLOT"+currentSlot+"flags", null);
    }

    /**
     * Recupera i flag parsati in un array di String.
     *
     * @return Un array di flags parsati.
     */
    public String[] getFlagsParsed(){
        String flags = getFlags();
        if (flags == null) return new String[0];
        return flags.split("_");
    }

    /**
     * Elimina i flags memorizzati.
     */
    public void flushFlags() {
        prefs.putString("SLOT"+currentSlot+"flags","");
        prefs.flush();
    }

    /**
     * Recupera l'ultima posizione memorizzata del giocatore.
     *
     * @return Un arrat di float con 2 valori, posizione x e posizione y del giocatore.
     */
    public float[] getPos() {
        float x = prefs.getFloat("SLOT"+currentSlot+"posX", 0f);
        float y = prefs.getFloat("SLOT"+currentSlot+"posY", 0f);
        return new float[]{x, y};
    }

    /**
     * Recupera tutte le prefs memorizzate dall'applicativo.
     *
     * @return un oggetto di tipo Preferencies.
     */
    public Preferences getPrefs() {
        return prefs;
    }
}
