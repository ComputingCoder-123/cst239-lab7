package edu.gcu.cst239.kabwe.elijah.lab7;

import static org.junit.jupiter.api.Assertions.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.OptionalDouble;
import org.junit.jupiter.api.Test;

class StreamsTest {
    @Test
    void categorySearchIgnoresCaseAndExcludesZeroStock() {
        assertEquals(
                List.of("Cable", "Keyboard"),
                StudentWork.availableInCategory(SampleData.items(), "accessories"));
    }

    @Test
    void matchingAndOptionalsHandlePopulatedAndEmptyInputs() {
        assertEquals(
                Optional.of(SampleData.items().get(5)),
                StudentWork.mostExpensiveAvailable(SampleData.items()));
        assertTrue(StudentWork.allPricesPositive(SampleData.items()));
        assertTrue(StudentWork.hasOutOfStockItem(SampleData.items()));

        assertEquals(Optional.empty(), StudentWork.mostExpensiveAvailable(List.of()));
        assertTrue(StudentWork.allPricesPositive(List.of()));
        assertFalse(StudentWork.hasOutOfStockItem(List.of()));
    }

    @Test
    void totalsInventoryValueAndAveragePriceMatchExpectedResults() {
        assertEquals(17, StudentWork.totalUnitsSold(SampleData.sales()));
        assertEquals(0, new BigDecimal("2420.00").compareTo(StudentWork.inventoryValue(SampleData.items())));

        OptionalDouble avg = StudentWork.averageAvailableUnitPrice(SampleData.items());
        assertTrue(avg.isPresent());
        assertEquals(OptionalDouble.empty(), StudentWork.averageAvailableUnitPrice(List.of()));
    }

    @Test
    void groupingAndIndexingHandleUniqueAndDuplicateIds() {
        Map<String, Long> counts = StudentWork.itemCountByCategory(SampleData.items());
        assertEquals(Map.of("Accessories", 4L, "Displays", 1L, "Furniture", 2L), counts);

        Map<Integer, CatalogItem> indexed = StudentWork.indexById(SampleData.items());
        assertEquals("Monitor", indexed.get(3).name());

        List<CatalogItem> withDuplicate = SampleData.items();
        withDuplicate.add(SampleData.items().get(0));
        assertThrows(IllegalStateException.class, () -> StudentWork.indexById(withDuplicate));
    }

    @Test
    void salesJoinUnsoldItemsAndRevenueBehaveAsExpected() {
        Map<Integer, Integer> soldById = StudentWork.unitsSoldByItemId(SampleData.sales());
        assertEquals(3, soldById.get(1));

        assertEquals(List.of("Desk", "Webcam"), StudentWork.unsoldItemNames(SampleData.items(), SampleData.sales()));
        assertEquals(0, new BigDecimal("595.00").compareTo(
                Tutorial.currentPriceRevenue(SampleData.items(), SampleData.sales())));

        List<Sale> badSale = List.of(new Sale(999, 99, 1, "Unknown item"));
        assertThrows(IllegalArgumentException.class, () ->
                Tutorial.currentPriceRevenue(SampleData.items(), badSale));
    }
}
