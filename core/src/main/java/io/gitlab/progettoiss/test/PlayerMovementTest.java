package io.gitlab.progettoiss.test;

import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import io.gitlab.progettoiss.model.entities.Player;
import org.junit.jupiter.api.Test;

import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.IntStream;

import static com.badlogic.gdx.math.MathUtils.random;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class PlayerMovementTest {

    private void logTestResult(String testName, String testDesc, String expected, String actual, boolean success) {
        JsonObject logEntry = new JsonObject();
        logEntry.addProperty("testName", testName);
        logEntry.addProperty("date", LocalDateTime.now().toString());
        logEntry.addProperty("description", testDesc);
        logEntry.addProperty("expected", expected);
        logEntry.addProperty("actual", actual);
        logEntry.addProperty("success", success);

        try (FileWriter writer = new FileWriter("playerMovementTest.json", true)) {
            Gson gson = new Gson();
            writer.write(gson.toJson(logEntry) + System.lineSeparator());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Test
    public void playerControlTest() {
        Player p = new Player(0, 0);
        Vector2 initialPosition = p.getPosition();

        // Controllo se il giocatore viene creato nella posizione giusta
        boolean creationSuccess = initialPosition.equals(new Vector2(0, 0));
        logTestResult("Player Creation Test", "Verifica posizione iniziale del giocatore", "(0, 0)", initialPosition.toString(), creationSuccess);
        assertEquals(new Vector2(0, 0), initialPosition);

        // Simulo una serie di spostamenti casuali nella mappa
        int newX = IntStream.generate(() -> random.nextInt(201) - 100)
            .limit(10) // 10 direzioni premute
            .sum();
        int newY = IntStream.generate(() -> random.nextInt(201) - 100)
            .limit(10)
            .sum();
        p.setPosition(newX, newY);

        // Controllo se il giocatore si sposta in quella direzione
        boolean movementSuccess = p.getPosition().equals(new Vector2(newX, newY));
        logTestResult("Player Movement Test", "Verifica spostamento del giocatore", "(" + newX + ", " + newY + ")", p.getPosition().toString(), movementSuccess);
        assertEquals(new Vector2(newX, newY), p.getPosition());
    }

    @Test
    public void playerCollisionTest() {
        // Simuliamo la mappa di gioco
        int[][] mappa = {
            {0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
            {0, 0, 0, 1, 1, 0, 0, 0, 0, 0},
            {0, 0, 0, 1, 1, 0, 0, 0, 0, 0},
            {0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
            {0, 0, 0, 1, 1, 0, 0, 0, 0, 0},
            {0, 0, 0, 1, 1, 0, 0, 0, 0, 0},
            {0, 0, 0, 0, 0, 0, 0, 0, 1, 1},
            {0, 0, 0, 0, 0, 0, 0, 0, 1, 1},
            {0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
            {0, 0, 0, 0, 0, 0, 0, 0, 0, 0}
        };

        // Definiamo la posizione e le dimensioni degli ostacoli e del giocatore
        Rectangle primoBlocco = new Rectangle(1, 3, 2, 2);
        Rectangle secondoBlocco = new Rectangle(4, 3, 2, 2);
        Rectangle terzoBlocco = new Rectangle(6, 8, 2, 2);
        Rectangle playerBlocco = new Rectangle(0, 0, 2, 2);

        // Lista delle collisioni orizzontali aspettate
        List<Vector2> collisioniOrizzontaliAspettate = Arrays.asList(
            new Vector2(0, 2), new Vector2(1, 2), new Vector2(2, 2),
            new Vector2(3, 2), new Vector2(4, 2), new Vector2(5, 2),
            new Vector2(6, 7), new Vector2(7, 7)
        );

        List<Vector2> collisioniOrizzontaliOttenute = new ArrayList<>();

        // Verifica collisioni orizzontali
        playerBlocco.setPosition(0, 0);
        for (int i = 0; i < mappa.length; i++) {
            for (int j = 0; j < mappa[i].length; j++) {
                playerBlocco.setPosition(i, j);
                if (playerBlocco.overlaps(primoBlocco) ||
                    playerBlocco.overlaps(secondoBlocco) ||
                    playerBlocco.overlaps(terzoBlocco)) {
                    collisioniOrizzontaliOttenute.add(new Vector2(i, j));
                    break;
                }
            }
        }

        boolean horizontalSuccess = collisioniOrizzontaliOttenute.equals(collisioniOrizzontaliAspettate);
        logTestResult("Player Collision Horizontal Test", "Verifica collisioni orizzontali", collisioniOrizzontaliAspettate.toString(), collisioniOrizzontaliOttenute.toString(), horizontalSuccess);
        assertEquals(collisioniOrizzontaliAspettate.size(), collisioniOrizzontaliOttenute.size());
        assertEquals(collisioniOrizzontaliAspettate, collisioniOrizzontaliOttenute);

        // Lista delle collisioni verticali aspettate
        List<Vector2> collisioniVerticaliAspettate = Arrays.asList(
            new Vector2(0, 2), new Vector2(0, 3), new Vector2(0, 4),
            new Vector2(5, 7), new Vector2(5, 8), new Vector2(5, 9)
        );

        List<Vector2> collisioniVerticaliOttenute = new ArrayList<>();

        // Verifica collisioni verticali
        for (int j = 0; j < mappa.length; j++) {
            for (int i = 0; i < mappa[j].length; i++) {
                playerBlocco.setPosition(i, j);
                if (playerBlocco.overlaps(primoBlocco) ||
                    playerBlocco.overlaps(secondoBlocco) ||
                    playerBlocco.overlaps(terzoBlocco)) {
                    collisioniVerticaliOttenute.add(new Vector2(i, j));
                    break;
                }
            }
        }

        boolean verticalSuccess = collisioniVerticaliOttenute.equals(collisioniVerticaliAspettate);
        logTestResult("Player Collision Vertical Test", "Verifica collisioni verticali", collisioniVerticaliAspettate.toString(), collisioniVerticaliOttenute.toString(), verticalSuccess);
        assertEquals(collisioniVerticaliAspettate.size(), collisioniVerticaliOttenute.size());
        assertEquals(collisioniVerticaliAspettate, collisioniVerticaliOttenute);
    }
}
