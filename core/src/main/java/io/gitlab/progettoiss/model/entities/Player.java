package io.gitlab.progettoiss.model.entities;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;

import java.util.List;

/**
 * La classe {@code Player} rappresenta il giocatore.
 * Gestisce le proprietà spaziali, le animazioni e la logica del giocatore.
 * Implementa il pattern Singleton per garantire una singola istanza del giocatore.
 */
public class Player {
    public static Player instance;
    private Texture spriteSheet;
    private Animation<TextureRegion> idleUpAnimation;
    private Animation<TextureRegion> idleDownAnimation;
    private Animation<TextureRegion> idleLeftAnimation;
    private Animation<TextureRegion> idleRightAnimation;
    private Animation<TextureRegion> walkUpAnimation;
    private Animation<TextureRegion> walkDownAnimation;
    private Animation<TextureRegion> walkLeftAnimation;
    private Animation<TextureRegion> walkRightAnimation;
    private Animation<TextureRegion> pickupUpAnimation;
    private Animation<TextureRegion> pickupDownAnimation;
    private Animation<TextureRegion> pickupLeftAnimation;
    private Animation<TextureRegion> pickupRightAnimation;
    private Animation<TextureRegion> readAnimation;

    private float animationTimer = 0f;
    private TextureRegion currentFrame;
    private String lastDirection = "down";
    private boolean isPickingUp = false;
    private boolean isReading = false;
    private final int FRAME_WIDTH = 16;
    private final int FRAME_HEIGHT = 32;
    private Rectangle playerBounds;
    private Vector2 position;
    private float speed = 8.5f;
    private boolean freeze = false;
    float unitScale = 1 / 32f;
    private List<Item> inventario;

    /**
     * Restituisce l'istanza del giocatore. Crea una nuova istanza se non esiste.
     *
     * @param x La coordinata x iniziale del giocatore.
     * @param y La coordinata y iniziale del giocatore.
     * @return L'istanza del giocatore.
     */
    public static Player getInstance(float x, float y) {
        if (instance == null) {
            instance = new Player(x, y); // Crea l'istanza se non esiste.
        }
        return instance;
    }

    /**
     * Costruttore del giocatore.
     *
     * @param x La coordinata x iniziale del giocatore.
     * @param y La coordinata y iniziale del giocatore.
     */
    public Player(float x, float y) {
        position = new Vector2(x, y);
        this.playerBounds = new Rectangle(x, y, FRAME_WIDTH * unitScale, FRAME_HEIGHT * unitScale);
    }

    /**
     * Carica gli sprite del giocatore da un file immagine e delega la creazione delle animazioni.
     * Comprende tutte le animazioni usate: idle, camminata, pickUp, lettura.
     */
    public void loadPlayerSprites() {
        spriteSheet = new Texture(Gdx.files.internal("player/Player.png"));

        TextureRegion[][] tmpFrames = TextureRegion.split(spriteSheet, FRAME_WIDTH, FRAME_HEIGHT);

        idleUpAnimation = createAnimationWaliking(tmpFrames[1], 6, 6);
        idleDownAnimation = createAnimationWaliking(tmpFrames[1], 18, 6);
        idleLeftAnimation = createAnimationWaliking(tmpFrames[1], 12, 6);
        idleRightAnimation = createAnimationWaliking(tmpFrames[1], 0, 6);

        walkUpAnimation = createAnimationWaliking(tmpFrames[2], 6, 6);
        walkDownAnimation = createAnimationWaliking(tmpFrames[2], 18, 6);
        walkLeftAnimation = createAnimationWaliking(tmpFrames[2], 12, 6);
        walkRightAnimation = createAnimationWaliking(tmpFrames[2], 0, 6);

        pickupDownAnimation = createAnimationPickup(tmpFrames[9], 36, 12);
        pickupUpAnimation = createAnimationPickup(tmpFrames[9], 12, 12);
        pickupRightAnimation = createAnimationPickup(tmpFrames[9], 0, 12);
        pickupLeftAnimation = createAnimationPickup(tmpFrames[9], 24, 12);

        readAnimation = createAnimationReading(tmpFrames[7], 4, 8);

        currentFrame = idleDownAnimation.getKeyFrame(0);
    }

    /**
     * Crea un'animazione per il movimento del giocatore.
     *
     * @param row La riga della texture da cui prelevare i frame.
     * @param start L'indice di partenza della sequenza di frame.
     * @param length Il numero di frame da usare nell'animazione.
     * @return L'animazione creata.
     */
    private Animation<TextureRegion> createAnimationWaliking(TextureRegion[] row, int start, int length) {
        TextureRegion[] frames = new TextureRegion[length];
        System.arraycopy(row, start, frames, 0, length);
        Animation<TextureRegion> animation = new Animation<>(0.15f, frames);
        animation.setPlayMode(Animation.PlayMode.LOOP);
        return animation;
    }

    /**
     * Crea un'animazione per il pick up degli oggetti.
     *
     * @param row La riga della texture da cui prelevare i frame.
     * @param start L'indice di partenza della sequenza di frame.
     * @param length Il numero di frame da usare nell'animazione.
     * @return L'animazione di pick up creata.
     */
    private Animation<TextureRegion> createAnimationPickup(TextureRegion[] row, int start, int length) {
        TextureRegion[] frames = new TextureRegion[length];
        System.arraycopy(row, start, frames, 0, length);
        Animation<TextureRegion> animation = new Animation<>(0.1f, frames);
        animation.setPlayMode(Animation.PlayMode.LOOP);
        return animation;
    }

    /**
     * Crea un'animazione per la lettura.
     *
     * @param row La riga della texture da cui prelevare i frame.
     * @param start L'indice di partenza della sequenza di frame.
     * @param length Il numero di frame da usare nell'animazione.
     * @return L'animazione di lettura creata.
     */
    private Animation<TextureRegion> createAnimationReading(TextureRegion[] row, int start, int length) {
        TextureRegion[] frames = new TextureRegion[length];
        System.arraycopy(row, start, frames, 0, length);
        Animation<TextureRegion> animation = new Animation<>(0.1f, frames);
        animation.setPlayMode(Animation.PlayMode.LOOP);
        return animation;
    }

    /**
     * Aggiorna lo stato del giocatore, includendo il movimento e le animazioni.
     *
     * @param collisionRectangles Lista di rettangoli per il controllo delle collisioni.
     */
    public void update(List<Rectangle> collisionRectangles) {
        animationTimer += Gdx.graphics.getDeltaTime();

        // Se il giocatore sta leggendo, usa l'animazione di lettura
        if (isReading) {
            currentFrame = readAnimation.getKeyFrame(animationTimer);
            if (readAnimation.isAnimationFinished(animationTimer)) {
                isReading = false;
            }
            return;
        }

        // Se il giocatore sta raccogliendo un oggeto, usa l'animazione di pickUp
        if (isPickingUp) {
            switch (lastDirection) {
                case "up":
                    currentFrame = pickupUpAnimation.getKeyFrame(animationTimer);
                    break;
                case "down":
                    currentFrame = pickupDownAnimation.getKeyFrame(animationTimer);
                    break;
                case "left":
                    currentFrame = pickupLeftAnimation.getKeyFrame(animationTimer);
                    break;
                case "right":
                    currentFrame = pickupRightAnimation.getKeyFrame(animationTimer);
                    break;
            }
            if (pickupUpAnimation.isAnimationFinished(animationTimer) ||
                pickupDownAnimation.isAnimationFinished(animationTimer) ||
                pickupLeftAnimation.isAnimationFinished(animationTimer) ||
                pickupRightAnimation.isAnimationFinished(animationTimer)) {
                isPickingUp = false;
            }
            return;
        }

        float oldX = position.x;
        float oldY = position.y;
        float velocityX = 0;
        float velocityY = 0;

        Rectangle tempRectX = new Rectangle(position.x, position.y, FRAME_WIDTH * unitScale, FRAME_HEIGHT * unitScale);
        Rectangle tempRectY = new Rectangle(position.x, position.y, FRAME_WIDTH * unitScale, FRAME_HEIGHT * unitScale);

        // Gestione input per muovere il giocatore
        boolean isWalking = false;
        if (!freeze) {
            if (Gdx.input.isKeyPressed(com.badlogic.gdx.Input.Keys.W)) {
                velocityY = speed * Gdx.graphics.getDeltaTime();
                isWalking = true;
                lastDirection = "up";
                currentFrame = walkUpAnimation.getKeyFrame(animationTimer);
            } else if (Gdx.input.isKeyPressed(com.badlogic.gdx.Input.Keys.S)) {
                velocityY = -speed * Gdx.graphics.getDeltaTime();
                isWalking = true;
                lastDirection = "down";
                currentFrame = walkDownAnimation.getKeyFrame(animationTimer);
            } else if (Gdx.input.isKeyPressed(com.badlogic.gdx.Input.Keys.A)) {
                velocityX = -speed * Gdx.graphics.getDeltaTime();
                isWalking = true;
                lastDirection = "left";
                currentFrame = walkLeftAnimation.getKeyFrame(animationTimer);
            } else if (Gdx.input.isKeyPressed(com.badlogic.gdx.Input.Keys.D)) {
                velocityX = speed * Gdx.graphics.getDeltaTime();
                isWalking = true;
                lastDirection = "right";
                currentFrame = walkRightAnimation.getKeyFrame(animationTimer);
            }
        }

        // Verifica collisione sull'asse X
        tempRectX.x += velocityX;
        boolean collisionX = false;
        for (Rectangle rect : collisionRectangles) {
            if (tempRectX.overlaps(rect)) {
                collisionX = true;
                break;
            }
        }

        // Verifica collisione sull'asse Y
        tempRectY.y += velocityY;
        boolean collisionY = false;
        for (Rectangle rect : collisionRectangles) {
            if (tempRectY.overlaps(rect)) {
                collisionY = true;
                break;
            }
        }

        // Aggiorna posizione del giocatore
        if (!collisionX) {
            position.x += velocityX;
        } else {
            position.x = oldX;
        }
        if (!collisionY) {
            position.y += velocityY;
        } else {
            position.y = oldY;
        }
        playerBounds.setPosition(position.x, position.y);

        // Se il giocatore non cammina, usa l'animazione idle
        if (!isWalking) {
            switch (lastDirection) {
                case "up":
                    currentFrame = idleUpAnimation.getKeyFrame(animationTimer);
                    break;
                case "down":
                    currentFrame = idleDownAnimation.getKeyFrame(animationTimer);
                    break;
                case "left":
                    currentFrame = idleLeftAnimation.getKeyFrame(animationTimer);
                    break;
                case "right":
                    currentFrame = idleRightAnimation.getKeyFrame(animationTimer);
                    break;
            }
        }
    }

    /**
     * Attiva l'animazione di pick up.
     */
    public void triggerPickup() {
        isPickingUp = true;
        animationTimer = 0;
    }

    /**
     * Attiva l'animazione di lettura del diario.
     */
    public void triggerReadDiary() {
        isReading = true;
        animationTimer = 0;
    }

    /**
     * Aggiunge un oggetto all'inventario del giocatore.
     *
     * @param item L'oggetto da aggiungere all'inventario.
     */
    public void addItem(Item item) {
        inventario.add(item);
    }

    /**
     * Renderizza il giocatore sulla scena.
     *
     * @param batch Il batch di rendering utilizzato per disegnare il giocatore.
     */
    public void render(SpriteBatch batch) {
        batch.draw(currentFrame, position.x, position.y, 1, 2);
    }

    /**
     * Resetta l'istanza del giocatore, effettivamente "uccidendo" il giocatore.
     */
    public void killPlayer() {
        instance = null;
    }

    /**
     * Imposta la posizione del giocatore.
     *
     * @param x La nuova coordinata x del giocatore.
     * @param y La nuova coordinata y del giocatore.
     */
    public void setPosition(float x, float y) {
        this.position = new Vector2(x, y);
    }

    /**
     * Blocca o sblocca il movimento del giocatore.
     *
     * @param freeze Stato del movimento: true per bloccare, false per sbloccare.
     */
    public void setFreeze(boolean freeze) {
        this.freeze = freeze;
    }

    /**
     * Imposta l'inventario del giocatore.
     *
     * @param inventario La lista di oggetti da impostare come inventario del giocatore.
     */
    public void setInventario(List<Item> inventario) {
        this.inventario = inventario;
    }

    /**
     * Restituisce i limiti del giocatore come rettangolo.
     *
     * @return Il rettangolo che rappresenta i limiti del giocatore.
     */
    public Rectangle getPlayerBounds() {
        return playerBounds;
    }

    /**
     * Restituisce la posizione del giocatore.
     *
     * @return La posizione del giocatore come oggetto Vector2.
     */
    public Vector2 getPosition() {
        return position;
    }

    /**
     * Restituisce l'inventario del giocatore.
     *
     * @return L'inventario del giocatore come lista di oggetti.
     */
    public List<Item> getInventario() {
        return inventario;
    }
}
