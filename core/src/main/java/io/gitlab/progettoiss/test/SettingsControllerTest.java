package io.gitlab.progettoiss.test;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import io.gitlab.progettoiss.model.Uroboro;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Test della classe SettingsController.
 * Questa classe testa il comportamento dei controlli per le impostazioni, inclusi
 * il pulsante per la modalità fullscreen, il salvataggio e il caricamento delle preferenze.
 */
class SettingsControllerTest {
    Uroboro game = Uroboro.getInstance();

    /**
     * setup() viene eseguito prima di ogni test.
     * Inizializza un'applicazione dummy e crea l'oggetto game necessario per i test.
     */
    @BeforeEach
    void setup(){
        DummyGameLoader.bootUpDummy();
        game = Uroboro.getInstance();
        game.createDummy();
    }

    /**
     * Metodo per registrare i risultati dei test in un file JSON.
     *
     * @param testName   Nome del test eseguito.
     * @param testDesc   Descrizione di cosa sta venendo testato.
     * @param expected   Risultato atteso.
     * @param actual     Risultato ottenuto.
     * @param success    Esito del test (true = superato, false = fallito).
     */
    private void logTestResult(String testName, String testDesc, String expected, String actual, boolean success) {
        JsonObject logEntry = new JsonObject();
        logEntry.addProperty("testName", testName);
        logEntry.addProperty("date", LocalDateTime.now().toString());
        logEntry.addProperty("description", testDesc);
        logEntry.addProperty("expected", expected);
        logEntry.addProperty("actual", actual);
        logEntry.addProperty("success", success);

        try (FileWriter writer = new FileWriter("settingsControllerTest.json", true)) {
            Gson gson = new Gson();
            writer.write(gson.toJson(logEntry) + System.lineSeparator());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Test per il pulsante fullscreen.
     */
    @Test
    void fullscreenButton() {
        String testName = "fullscreenButton";
        String testDesc = "Verifica che il pulsante fullscreen imposti correttamente la modalità a schermo intero.";

        game.saveManager.saveFullscreen(true);
        boolean fullScreen = game.saveManager.getFullscreen();
        boolean success = fullScreen;
        logTestResult(testName, testDesc, "true", String.valueOf(fullScreen), success);
        assertTrue(fullScreen);

        game.saveManager.saveFullscreen(false);
        fullScreen = game.saveManager.getFullscreen();
        success = !fullScreen;
        logTestResult(testName, testDesc, "false", String.valueOf(fullScreen), success);
        assertFalse(fullScreen);
    }

    /**
     * Test per il pulsante windowed (finestra).
     */
    @Test
    void windowedButton() {
        String testName = "windowedButton";
        String testDesc = "Verifica che il pulsante per la modalità finestra imposti correttamente la dimensione della finestra.";

        int[] sizes = game.saveManager.getWindowed();
        int width = game.saveManager.expectedWindowedWidth;
        int height = game.saveManager.expectedWindowedHeight;
        boolean success = sizes[0] == width && sizes[1] == height;
        logTestResult(testName, testDesc, "1280x720", sizes[0] + "x" + sizes[1], success);

        assertEquals(width, sizes[0]);
        assertEquals(height, sizes[1]);
    }

    /**
     * Test per il salvataggio delle preferenze.
     */
    @Test
    public void testSave() {
        String testName = "testSave";
        String testDesc = "Verifica che le preferenze vengano salvate correttamente.";

        game.saveManager.saveVolume(0.2f);
        game.saveManager.saveVSync(true);
        game.saveManager.saveFullscreen(false);

        boolean success = game.saveManager.getVolume() == 0.2f && game.saveManager.getVSync() && !game.saveManager.getFullscreen();
        logTestResult(testName, testDesc, "Volume: 0.2, VSync: true, Fullscreen: false", "Volume: " + game.saveManager.getVolume() + ", VSync: " + game.saveManager.getVSync() + ", Fullscreen: " + game.saveManager.getFullscreen(), success);

        assertEquals(0.2f, game.saveManager.getVolume());
        assertTrue(game.saveManager.getVSync());
        assertFalse(game.saveManager.getFullscreen());
    }

    /**
     * Test per il caricamento delle preferenze salvate.
     */
    @Test
    public void loadShouldLoadSaves() {
        String testName = "loadShouldLoadSaves";
        String testDesc = "Verifica che le preferenze salvate vengano correttamente caricate.";

        game.saveManager.getPrefs().putFloat("volume", 1f);
        game.saveManager.getPrefs().putBoolean("vsync", false);
        game.saveManager.getPrefs().putBoolean("fullscreen", true);
        game.saveManager.getPrefs().flush();

        game.saveManager.loadPrefs();

        boolean success = game.saveManager.getVolume() == 1f && !game.saveManager.getVSync() && game.saveManager.getFullscreen();
        logTestResult(testName, testDesc, "Volume: 1, VSync: false, Fullscreen: true", "Volume: " + game.saveManager.getVolume() + ", VSync: " + game.saveManager.getVSync() + ", Fullscreen: " + game.saveManager.getFullscreen(), success);

        assertEquals(1f, game.saveManager.getVolume());
        assertFalse(game.saveManager.getVSync());
        assertTrue(game.saveManager.getFullscreen());
    }
}
