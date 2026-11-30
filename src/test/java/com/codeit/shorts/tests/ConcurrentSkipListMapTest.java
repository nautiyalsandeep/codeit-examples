package com.codeit.shorts.tests;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentSkipListMap;

import static org.junit.jupiter.api.Assertions.*;

/**
 * codeit Short #001: "Java Has No ConcurrentTreeMap. Use This Instead"
 *
 * <p>One test per claim made in the video, in the order the video makes them.
 * Run with: {@code ./gradlew test --tests "com.codeit.shorts.tests.ConcurrentSkipListMapTest"}
 */
@DisplayName("#001 ConcurrentSkipListMap: claims from the Short")
class ConcurrentSkipListMapTest {

    /** The exact map built in the video. */
    private ConcurrentSkipListMap<Integer, String> orders;

    @BeforeEach
    void buildOrdersFromTheVideo() {
        orders = new ConcurrentSkipListMap<>();
        orders.put(105, "Order C");
        orders.put(100, "Order A");
        orders.put(110, "Order D");
        orders.put(102, "Order B");
    }

    @Test
    @DisplayName("\"Add keys in any order, and they come out sorted\" → on screen: 100, 102, 105, 110")
    void keepsThemSorted() {
        // List comparison checks order; Set.equals would pass even if unsorted.
        assertIterableEquals(List.of(100, 102, 105, 110), new ArrayList<>(orders.keySet()));
    }

    @Test
    @DisplayName("\"firstKey() gives the lowest key\" → on screen: 100")
    void firstKeyGivesTheLowest() {
        assertEquals(100, orders.firstKey());
    }

    @Test
    @DisplayName("\"ceilingKey() rounds up to the nearest key\" → on screen: ceilingKey(103) = 105")
    void ceilingKeyRoundsUp() {
        assertFalse(orders.containsKey(103));
        assertEquals(105, orders.ceilingKey(103));
    }

    @Test
    @DisplayName("\"headMap() returns every entry below a key, without the key itself\" → on screen: {100=Order A, 102=Order B}")
    void headMapGivesEverythingBelow() {
        // Map equality also proves 105 is left out.
        assertEquals(Map.of(100, "Order A", 102, "Order B"), orders.headMap(105));
    }

    @Test
    @DisplayName("\"tailMap() returns the key itself and every entry above it\" → on screen: {105=Order C, 110=Order D}")
    void tailMapGives105AndUp() {
        // Map equality also proves 105 is kept.
        assertEquals(Map.of(105, "Order C", 110, "Order D"), orders.tailMap(105));
    }

    @Test
    @DisplayName("\"pollFirstEntry() grabs the lowest entry and removes it\" → on screen: 100=Order A, removed")
    void pollFirstEntryTakesOut100() {
        assertEquals(Map.entry(100, "Order A"), orders.pollFirstEntry());
        assertFalse(orders.containsKey(100));
    }

    @Test
    @DisplayName("Gotcha: \"No null keys...\"")
    void noNullKeys() {
        assertThrows(NullPointerException.class, () -> orders.put(null, "Order X"));
    }

    @Test
    @DisplayName("Gotcha: \"...or values\"")
    void noNullValues() {
        assertThrows(NullPointerException.class, () -> orders.put(120, null));
    }

    @Test
    @DisplayName("Gotcha card: \"null means 'not found'\"")
    void nullMeansNotFound() {
        assertNull(orders.get(999));
    }
}
