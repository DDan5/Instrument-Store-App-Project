package persistence;

import model.Instrument;
import model.Store;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class JsonReaderTest extends JsonTest {

    @Test
    void testReaderNonExistentFile() {
        JsonReader reader = new JsonReader("./data/noSuchFile.json");
        try {
            Store store = reader.read();
            fail("IOException expected");
        } catch (IOException e) {
            // pass
        }
    }

    @Test
    void testReaderEmptyStore() {
        JsonReader reader = new JsonReader("./data/testReaderEmptyStore.json");
        try {
            Store store = reader.read();
            assertEquals(0, store.getAvailableInstrumentCount());
            assertEquals(0, store.getSoldInstrumentCount());
            assertEquals(0, store.getAllInstruments().size());
        } catch (IOException e) {
            fail("Couldn't read from file");
        }
    }

    @Test
    void testReaderGeneralStore() {
        JsonReader reader = new JsonReader("./data/testReaderGeneralStore.json");
        try {
            Store store = reader.read();
            
            // Check available instruments
            assertEquals(2, store.getAvailableInstrumentCount());
            List<Instrument> availableInstruments = store.getAvailableInstruments();
            assertEquals(2, availableInstruments.size());
            checkInstrument("Fender Stratocaster", "Guitar", 1200.00, true, false, availableInstruments.get(0));
            checkInstrument("Yamaha Piano", "Piano", 2500.00, false, false, availableInstruments.get(1));
            
            // Check sold instruments
            assertEquals(1, store.getSoldInstrumentCount());
            List<Instrument> soldInstruments = store.getSoldInstruments();
            assertEquals(1, soldInstruments.size());
            checkInstrument("Gibson Les Paul", "Guitar", 1800.00, false, true, soldInstruments.get(0));
            
            // Check all instruments combined
            assertEquals(3, store.getAllInstruments().size());
            
        } catch (IOException e) {
            fail("Couldn't read from file");
        }
    }

    @Test
    void testReaderStoreWithOnlyAvailableInstruments() {
        JsonReader reader = new JsonReader("./data/testReaderOnlyAvailable.json");
        try {
            Store store = reader.read();
            
            assertEquals(2, store.getAvailableInstrumentCount());
            assertEquals(0, store.getSoldInstrumentCount());
            
            List<Instrument> availableInstruments = store.getAvailableInstruments();
            assertEquals(2, availableInstruments.size());
            checkInstrument("Ibanez Bass", "Bass", 800.00, true, false, availableInstruments.get(0));
            checkInstrument("Roland Keyboard", "Keyboard", 600.00, false, false, availableInstruments.get(1));
            
        } catch (IOException e) {
            fail("Couldn't read from file");
        }
    }

    @Test
    void testReaderStoreWithOnlySoldInstruments() {
        JsonReader reader = new JsonReader("./data/testReaderOnlySold.json");
        try {
            Store store = reader.read();
            
            assertEquals(0, store.getAvailableInstrumentCount());
            assertEquals(2, store.getSoldInstrumentCount());
            
            List<Instrument> soldInstruments = store.getSoldInstruments();
            assertEquals(2, soldInstruments.size());
            checkInstrument("Martin Acoustic", "Guitar", 1500.00, false, true, soldInstruments.get(0));
            checkInstrument("DW Drum Set", "Drums", 2200.00, true, true, soldInstruments.get(1));
            
        } catch (IOException e) {
            fail("Couldn't read from file");
        }
    }
}