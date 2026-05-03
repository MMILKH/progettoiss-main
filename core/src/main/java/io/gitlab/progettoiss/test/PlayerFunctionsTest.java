package io.gitlab.progettoiss.test;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import io.gitlab.progettoiss.model.Uroboro;
import io.gitlab.progettoiss.model.entities.Item;
import io.gitlab.progettoiss.model.entities.Player;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.IntStream;

import static com.badlogic.gdx.math.MathUtils.random;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class PlayerFunctionsTest {

    private Uroboro game;

    @BeforeEach
    void setup() {
        // Configura un'istanza di gioco per i test
        DummyGameLoader.bootUpDummy();
        game = Uroboro.getInstance();
        game.createDummy();
    }

    /**
     * Genera un nome casuale di lunghezza specificata, utilizzando caratteri alfabetici.
     */
    private String generateRandomName(int length) {
        return IntStream.generate(() -> random.nextInt('z' - 'A' + 1) + 'A') // Numeri ASCII tra 'A' e 'z'
            .filter(ascii -> (ascii <= 'Z' || ascii >= 'a')) // Escludi simboli tra 'Z' e 'a'
            .limit(length)
            .mapToObj(ascii -> String.valueOf((char) ascii)) // Converti in char e poi in String
            .reduce("", String::concat);
    }

    /**
     * Registra i risultati del test in un file JSON.
     */
    private void logTestResult(String testName, String description, Object expected, Object actual, boolean success) {
        Map<String, Object> result = new HashMap<>();
        result.put("testName", testName);
        result.put("description", description);
        result.put("expected", expected);
        result.put("actual", actual);
        result.put("success", success);

        Gson gson = new GsonBuilder().setPrettyPrinting().create();
        try (FileWriter writer = new FileWriter("playerFunctionsTest.json", true)) {
            gson.toJson(result, writer);
            writer.write(System.lineSeparator());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Test
    void CanAddItemToInventoryTest() {
        Player player = new Player(0, 0);
        Item testItem = new Item("Test Item", "Nome Test");
        List<Item> inventario = new ArrayList<>();
        player.setInventario(inventario);
        // Aggiungi l'item all'inventario del giocatore
        player.addItem(testItem);

        // Verifica che l'item sia stato aggiunto correttamente
        boolean success = true;
        try {
            assertEquals(1, player.getInventario().size(), "L'inventario dovrebbe contenere un item.");
            assertEquals(testItem, player.getInventario().get(0), "L'item nell'inventario non corrisponde a quello aggiunto.");
            assertEquals(testItem.getId(), player.getInventario().get(0).getId(), "L'ID dell'item non corrisponde.");
            assertEquals(testItem.getNome(), player.getInventario().get(0).getNome(), "Il nome dell'item non corrisponde.");
        } catch (AssertionError e) {
            success = false;
        }
        logTestResult("CanAddItemToInventoryTest", "Verifica l'aggiunta di un item all'inventario", testItem, player.getInventario().get(0), success);
    }

    @Test
    void CanSetAndRetrieveFlagsTest() {
        // Configura il salvataggio
        game.saveManager.setCurrentSlot(1);
        game.saveManager.flushFlags();

        // Genera e aggiungi un flag casuale
        String randomFlag = generateRandomName(7);
        game.saveManager.addFlag(randomFlag);

        // Verifica che il flag sia stato aggiunto e recuperato correttamente
        boolean success = true;
        try {
            assertEquals(1, game.saveManager.getFlagsParsed().length, "Dovrebbe esserci un solo flag salvato.");
            assertEquals(randomFlag, game.saveManager.getFlagsParsed()[0], "Il flag salvato non corrisponde a quello aggiunto.");
        } catch (AssertionError e) {
            success = false;
        }
        logTestResult("CanSetAndRetrieveFlagsTest", "Verifica la gestione dei flag nel salvataggio", randomFlag, game.saveManager.getFlagsParsed()[0], success);
    }

    @Test
    void CanSaveAndRetrieveItemsTest() {
        // Configura il salvataggio
        game.saveManager.setCurrentSlot(1);
        game.saveManager.flushItems();

        // Genera e aggiungi un item casuale
        String randomItemName = generateRandomName(4);
        game.saveManager.addItem(randomItemName);

        // Verifica che l'item sia stato aggiunto e recuperato correttamente
        boolean success = true;
        try {
            assertEquals(1, game.saveManager.getItemParsed().length, "Dovrebbe esserci un solo item salvato.");
            assertEquals(randomItemName, game.saveManager.getItemParsed()[0], "L'item salvato non corrisponde a quello aggiunto.");
        } catch (AssertionError e) {
            success = false;
        }
        logTestResult("CanSaveAndRetrieveItemsTest", "Verifica la gestione degli item nel salvataggio", randomItemName, game.saveManager.getItemParsed()[0], success);
    }
}
