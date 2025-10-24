package persistence;

import model.Instrument;
import model.Store;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class JsonWriterTest extends JsonTest {

    @Test
    void testWriterInvalidFile() {
        try {
            JsonWriter writer = new JsonWriter("./data/my\0illegal:fileName.json");
            writer.open();
            fail("IOException was expected");
        } catch (IOException e) {
            // pass
        }
    }

    @Test
    void testWriterEmptyStore() {
        try {
            Store store = new Store();
            JsonWriter writer = new JsonWriter("./data/testWriterEmptyStore.json");
            writer.open();
            writer.write(store);
            writer.close();

            JsonReader reader = new JsonReader("./data/testWriterEmptyStore.json");
            store = reader.read();
            assertEquals(0, store.getAvailableInstrumentCount());
            assertEquals(0, store.getSoldInstrumentCount());
            assertEquals(0, store.getAllInstruments().size());
        } catch (IOException e) {
            fail("Exception should not have been thrown");
        }
    }

    @Test
    void testWriterGeneralStore() {
        try {
            Store store = new Store();
            Instrument guitar = new Instrument("Fender CD", "Guitar", 1200.00);
            Instrument piano = new Instrument("Yamaha Piano", "Piano", 2500.00);

            store.addInstrument(guitar);
            store.addInstrument(piano);

            store.removeInstrument("Fender CD");
            guitar.setSold(true);

            JsonWriter writer = new JsonWriter("./data/testWriterGeneralStore.json");
            writer.open();
            writer.write(store);
            writer.close();

            JsonReader reader = new JsonReader("./data/testWriterGeneralStore.json");
            store = reader.read();

            List<Instrument> available = store.getAvailableInstruments();
            List<Instrument> sold = store.getSoldInstruments();

            assertEquals(1, available.size());
            assertEquals(1, sold.size());
            checkInstrument("Yamaha Piano", "Piano", 2500.00, false, false, available.get(0));
            checkInstrument("Fender CD", "Guitar", 1200.00, false, true, sold.get(0));

        } catch (IOException e) {
            fail("Exception should not have been thrown");
        }
    }

    @Test
    void testWriterStoreWithOnlyAvailableInstruments() {
        try {
            Store store = new Store();
            Instrument guitar = new Instrument("Gibson Les Paul", "Guitar", 1800.00);
            Instrument drums = new Instrument("Pearl Drum Set", "Drums", 1500.00);

            store.addInstrument(guitar);
            store.addInstrument(drums);

            JsonWriter writer = new JsonWriter("./data/testWriterOnlyAvailable.json");
            writer.open();
            writer.write(store);
            writer.close();

            JsonReader reader = new JsonReader("./data/testWriterOnlyAvailable.json");
            store = reader.read();

            assertEquals(2, store.getAvailableInstrumentCount());
            assertEquals(0, store.getSoldInstrumentCount());

            List<Instrument> availableInstruments = store.getAvailableInstruments();
            assertEquals(2, availableInstruments.size());
            checkInstrument("Gibson Les Paul", "Guitar", 1800.00, false, false, availableInstruments.get(0));
            checkInstrument("Pearl Drum Set", "Drums", 1500.00, false, false, availableInstruments.get(1));

        } catch (IOException e) {
            fail("Exception should not have been thrown");
        }
    }

    @Test
    void testWriterStoreWithOnlySoldInstruments() {
        try {
            Store store = new Store();
            Instrument violin = new Instrument("Stradivarius Violin", "Violin", 5000.00);
            Instrument saxophone = new Instrument("Yamaha Saxophone", "Saxophone", 1200.00);

            store.addInstrument(violin);
            store.addInstrument(saxophone);

            // Sell both instruments
            store.removeInstrument("Stradivarius Violin");
            store.removeInstrument("Yamaha Saxophone");

            JsonWriter writer = new JsonWriter("./data/testWriterOnlySold.json");
            writer.open();
            writer.write(store);
            writer.close();

            JsonReader reader = new JsonReader("./data/testWriterOnlySold.json");
            store = reader.read();

            assertEquals(0, store.getAvailableInstrumentCount());
            assertEquals(2, store.getSoldInstrumentCount());

            List<Instrument> soldInstruments = store.getSoldInstruments();
            assertEquals(2, soldInstruments.size());
            checkInstrument("Stradivarius Violin", "Violin", 5000.00, false, true, soldInstruments.get(0));
            checkInstrument("Yamaha Saxophone", "Saxophone", 1200.00, false, true, soldInstruments.get(1));

        } catch (IOException e) {
            fail("Exception should not have been thrown");
        }
    }
}