package io.gitlab.progettoiss.controller;

import com.badlogic.gdx.maps.MapLayer;
import com.badlogic.gdx.maps.MapObject;
import com.badlogic.gdx.maps.MapObjects;
import com.badlogic.gdx.maps.objects.RectangleMapObject;
import com.badlogic.gdx.maps.tiled.TiledMap;
import com.badlogic.gdx.maps.tiled.TmxMapLoader;
import com.badlogic.gdx.maps.tiled.renderers.OrthogonalTiledMapRenderer;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.utils.Timer;

import java.util.ArrayList;
import java.util.List;

/**
 * La classe {@code MapManager} gestisce il caricamento, il rendering, le collisioni e la logica del layer nelle mappe di gioco.
 * Implementa il pattern Singleton per garantire una sola istanza della classe.
 */
public class MapManager {
    private static MapManager instance;
    private TiledMap currentMap;
    private String currentMapName;
    private OrthogonalTiledMapRenderer mapRenderer;
    private TmxMapLoader mapLoader;
    private ArrayList<Rectangle> collisionRects;
    private ArrayList<MapObject> transitionObjects;
    private ArrayList<MapObject> interactionObjects;
    private ArrayList<MapObject> pickupObjects;
    private float unitScale = 1/16f;
    private boolean itemCollected = false;

    /**
     * Restituisce l'istanza di MapManager. Se non esiste, la crea.
     * @return l'istanza di MapManager
     */
    public static MapManager getInstance() {
        if (instance == null) {
            instance = new MapManager();
        }
        return instance;
    }

    /**
     * Costruttore della classe MapManager. Inizializza il mapLoader e le liste per collisioni, transizioni, interazioni e oggetti raccoglibili.
     */
    public MapManager() {
        mapLoader = new TmxMapLoader();
        collisionRects = new ArrayList<>();
        transitionObjects = new ArrayList<>();
        interactionObjects = new ArrayList<>();
        pickupObjects = new ArrayList<>();
    }

    /**
     * Carica una mappa specificata e gestisce la visibilità degl layer oggetti in base agli item già raccolti nella mappa.
     *
     * @param mapName nome del file della mappa
     * @param items lista degli oggetti raccolti
     */
    public void loadMap(String mapName, List<String> items) {
        if (currentMap != null) currentMap.dispose();
        currentMap = mapLoader.load(mapName);
        mapRenderer = new OrthogonalTiledMapRenderer(currentMap, 1 / 16f);
        this.currentMapName = mapName;
        updateCollisionData();

        // Controlla se la mappa corrente ha un oggetto già preso e lo toglie dalla mappa
        if (
            (mapName.equals("maps/mappaGelato/Gelato.tmx") && items.contains("foto1")) ||
            (mapName.equals("maps/mappaPalestra/Palestra.tmx") && items.contains("foto2")) ||
            (mapName.equals("maps/mappaOspedale2/Ospedale2.tmx") && items.contains("foto3")) ||
            (mapName.equals("maps/mappaAppartamento/Appartamento.tmx") && items.contains("paperella")) ||
            (mapName.equals("maps/mappaCentro/Centro.tmx") && items.contains("giornale")) ||
            (mapName.equals("maps/mappaOspedale1/Ospedale1.tmx") && items.contains("cartella")) ||
            (mapName.equals("maps/mappaUfficio/Ufficio.tmx") && items.contains("assunzioni"))
        ) {
            // Cicla in tutti gli oggetti di mappa del layer raccoglibili ed interaction e li rimuove
            MapObjects raccoglibiliObjects = currentMap.getLayers().get("raccoglibili").getObjects();
            for (MapObject object : raccoglibiliObjects) {
                object.getProperties().put("raccolto", true);
                currentMap.getLayers().get("oggetti").setVisible(false);
            }
            MapObjects interactionsObjects = currentMap.getLayers().get("interactions").getObjects();
            for (MapObject object : interactionsObjects) {
                object.getProperties().put("visto", true);
            }
        }
        if (
            (mapName.equals("maps/mappaGelato/Gelato.tmx") && !items.contains("foto1")) ||
            (mapName.equals("maps/mappaPalestra/Palestra.tmx") && !items.contains("foto2")) ||
            (mapName.equals("maps/mappaOspedale2/Ospedale2.tmx") && !items.contains("foto3"))
        ) {
            itemCollected = false;
            Timer.schedule(new Timer.Task() {
                @Override
                public void run() {
                    // Se non è stato trovato l'oggetto, imposta la visibilità
                    if (!itemCollected) {
                        currentMap.getLayers().get("oggetti").setVisible(true);
                    }
                }
            }, 30);
        }
    }

    /**
     * Aggiorna i dati di collisione, transizione, interazione e oggetti raccoglibili.
     */
    private void updateCollisionData() {
        collisionRects.clear();
        transitionObjects.clear();
        interactionObjects.clear();
        pickupObjects.clear();
        // Recupera rettangoli di collisione
        MapLayer collisionLayer = currentMap.getLayers().get("CollisionLayer");
        if (collisionLayer != null) {
            for (MapObject object : collisionLayer.getObjects()) {
                if (object instanceof RectangleMapObject) {
                    Rectangle rect = ((RectangleMapObject) object).getRectangle();

                    rect.x *= unitScale;
                    rect.y *= unitScale;
                    rect.width *= unitScale;
                    rect.height *= unitScale;
                    collisionRects.add(rect);
                }
            }
        }
        // Recupera oggetti di transizione
        MapLayer transitionLayer = currentMap.getLayers().get("transitions");
        if (transitionLayer != null) {
            for (MapObject object : transitionLayer.getObjects()) {
                if (object instanceof RectangleMapObject) {
                    RectangleMapObject rectangleObject = (RectangleMapObject) object;
                    Rectangle rect = ((RectangleMapObject) object).getRectangle();

                    rect.x *= unitScale;
                    rect.y *= unitScale;
                    rect.width *= unitScale;
                    rect.height *= unitScale;

                    transitionObjects.add(rectangleObject);
                }
            }
        }
        // Recupera tutte le interazioni
        MapLayer interactionLayer = currentMap.getLayers().get("interactions");
        if (interactionLayer != null) {
            for (MapObject object : interactionLayer.getObjects()) {
                if (object instanceof RectangleMapObject) {
                    RectangleMapObject rectangleObject = (RectangleMapObject) object;
                    Rectangle rect = ((RectangleMapObject) object).getRectangle();

                    rect.x *= unitScale;
                    rect.y *= unitScale;
                    rect.width *= unitScale;
                    rect.height *= unitScale;

                    interactionObjects.add(rectangleObject);
                }
            }
        }
        // Recupera tutte le interazioni di oggetti raccoglibili
        MapLayer pickupLayer = currentMap.getLayers().get("raccoglibili");
        if (pickupLayer != null) {
            for (MapObject object : pickupLayer.getObjects()) {
                if (object instanceof RectangleMapObject) {
                    RectangleMapObject rectangleObject = (RectangleMapObject) object;
                    Rectangle rect = ((RectangleMapObject) object).getRectangle();

                    rect.x *= unitScale;
                    rect.y *= unitScale;
                    rect.width *= unitScale;
                    rect.height *= unitScale;

                    pickupObjects.add(rectangleObject);
                }
            }
        }
    }

    /**
     * Controlla se c'è una transizione in corso con il rettangolo del giocatore.
     *
     * @param playerBounds il rettangolo che rappresenta la posizione del giocatore
     * @return l'oggetto di transizione se esiste, null altrimenti
     */
    public MapObject checkTransition(Rectangle playerBounds) {
        for (MapObject transitionObject : transitionObjects) {
            if (transitionObject instanceof RectangleMapObject) {
                Rectangle transitionArea = ((RectangleMapObject) transitionObject).getRectangle();
                if (playerBounds.overlaps(transitionArea)) {
                    return transitionObject;
                }
            }
        }
        return null;
    }

    /**
     * Controlla se c'è un'area di interazione della finestra di dialogo in corso con il rettangolo del giocatore.
     *
     * @param playerBounds il rettangolo che rappresenta la posizione del giocatore
     * @return l'oggetto di interazione se esiste, null altrimenti
     */
    public MapObject checkInteraction(Rectangle playerBounds) {
        for (MapObject interactionObject : interactionObjects) {
            if (interactionObject instanceof RectangleMapObject) {
                Rectangle interactionArea = ((RectangleMapObject) interactionObject).getRectangle();
                if (playerBounds.overlaps(interactionArea)) {
                    return interactionObject;
                }
            }
        }
        return null;
    }

    /**
     * Controlla se c'è un evento di oggetto raccoglibile in corso con il rettangolo del giocatore.
     *
     * @param playerBounds il rettangolo che rappresenta la posizione del giocatore
     * @return l'oggetto raccoglibile se esiste, null altrimenti
     */
    public MapObject checkPickup(Rectangle playerBounds) {
        for (MapObject pickupObject : pickupObjects) {
            if (pickupObject instanceof RectangleMapObject) {
                Rectangle pickupArea = ((RectangleMapObject) pickupObject).getRectangle();
                if (playerBounds.overlaps(pickupArea)) {
                    return pickupObject;
                }
            }
        }
        return null;
    }

    /**
     * Renderizza i layer di sfondo della mappa, adattandosi alla vista della telecamera.
     *
     * @param camera la telecamera da utilizzare per il rendering
     */
    public void renderBackgroundLayers(OrthographicCamera camera) {
        if (currentMap != null) {
            mapRenderer.setView(camera);
            for (int i = 0; i < currentMap.getLayers().getCount() - 2; i++) {
                mapRenderer.render(new int[]{i});
            }
        }
    }

    /**
     * Renderizza il layer in primo piano della mappa, adattandosi alla vista della telecamera.
     *
     * @param camera la telecamera da utilizzare per il rendering
     */
    public void renderForegroundLayer(OrthographicCamera camera) {
        if (currentMap != null) {
            mapRenderer.setView(camera);
            for (int i = currentMap.getLayers().getCount()-2; i < currentMap.getLayers().getCount() ; i++) {
                mapRenderer.render(new int[]{i});
            }
        }
    }

    /**
     * Pulisce l'istanza di MapManager, impostando a null l'istanza singleton.
     */
    public void dispose() {
        instance = null;
    }

    /**
     * Imposta lo stato di raccolta dell'oggetto.
     *
     * @param itemCollected lo stato di raccolta dell'oggetto
     */
    public void setItemCollected(boolean itemCollected) {
        this.itemCollected = itemCollected;
    }

    /**
     * Restituisce la lista dei rettangoli di collisione.
     *
     * @return la lista dei rettangoli di collisione
     */
    public ArrayList<Rectangle> getCollisionRectangles() {
        return collisionRects;
    }

    /**
     * Restituisce la mappa corrente.
     *
     * @return la mappa corrente
     */
    public TiledMap getCurrentMap() {
        return currentMap;
    }

    /**
     * Restituisce il nome della mappa corrente.
     *
     * @return il nome della mappa corrente
     */
    public String getCurrentMapName() {
        return currentMapName;
    }
}
