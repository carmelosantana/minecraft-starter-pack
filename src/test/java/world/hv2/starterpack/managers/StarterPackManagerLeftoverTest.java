package world.hv2.starterpack.managers;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.Test;

class StarterPackManagerLeftoverTest {

    @Test
    void dropsExactlyTheReturnedLeftovers() {
        List<String> dropped = new ArrayList<>();
        int count = StarterPackManager.dropLeftovers(Map.of(0, "left-over"), dropped::add);
        assertEquals(1, count);
        assertEquals(List.of("left-over"), dropped);
    }

    @Test
    void dropsNothingWhenEverythingFit() {
        List<String> dropped = new ArrayList<>();
        assertEquals(0, StarterPackManager.dropLeftovers(Map.<Integer, String>of(), dropped::add));
        assertEquals(List.of(), dropped);
    }
}
