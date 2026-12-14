package edu.gcu.cst239.kabwe.elijah.lab7;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

class CollectionsTest {
    @Test
    void removeByValueRemovesOnlyTheFirstMatch() {
        List<String> names = new ForwardingList<>();
        names.add("Ada");
        names.add("Grace");
        names.add("Ada");

        boolean removed = names.remove("Ada");
        assertTrue(removed);
        assertEquals(List.of("Grace", "Ada"), names);
    }

    @Test
    void positionalAddPreservesIterationOrder() {
        List<String> names = new ForwardingList<>();
        names.add("Ada");
        names.add("Grace");
        names.add(1, "James");

        List<String> visited = new ArrayList<>();
        for (String name : names) {
            visited.add(name);
        }
        assertEquals(List.of("Ada", "James", "Grace"), visited);
    }

    @Test
    void searchDistinguishesFirstAndLastMatch() {
        List<String> names = new ForwardingList<>();
        names.add("Ada");
        names.add("Grace");
        names.add("Ada");

        assertTrue(names.contains("Ada"));
        assertEquals(0, names.indexOf("Ada"));
        assertEquals(2, names.lastIndexOf("Ada"));
        assertEquals(-1, names.indexOf("Linus"));
    }

    @Test
    void setReplacesWithoutChangingSize() {
        List<String> names = new ForwardingList<>();
        names.add("Ada");
        names.add("Grace");
        int sizeBefore = names.size();

        String previous = names.set(1, "Linus");
        assertEquals("Grace", previous);
        assertEquals("Linus", names.get(1));
        assertEquals(sizeBefore, names.size());
    }

    @Test
    void iteratorRemovalUpdatesTheList() {
        List<String> names = new ForwardingList<>();
        names.add("Ada");
        names.add("Grace");
        names.add("James");

        Iterator<String> iterator = names.iterator();
        assertTrue(iterator.hasNext());
        assertEquals("Ada", iterator.next());
        iterator.remove();

        assertEquals(List.of("Grace", "James"), names);
        assertTrue(iterator.hasNext());
        assertEquals("Grace", iterator.next());
    }

    @Test
    void studentSetRejectsDuplicateCatalogRecords() {
        StudentSet<CatalogItem> set = new StudentSet<>();
        CatalogItem first = new CatalogItem(1, "Keyboard", "Accessories", new java.math.BigDecimal("45.00"), 12);
        CatalogItem duplicate = new CatalogItem(1, "Keyboard", "Accessories", new java.math.BigDecimal("45.00"), 12);

        assertTrue(set.add(first));
        assertFalse(set.add(duplicate));
        assertEquals(1, set.size());
    }

    @Test
    void studentSetEqualityIgnoresInsertionOrder() {
        StudentSet<String> firstSet = new StudentSet<>();
        firstSet.add("Ada");
        firstSet.add("Grace");

        StudentSet<String> secondSet = new StudentSet<>();
        secondSet.add("Grace");
        secondSet.add("Ada");

        assertEquals(firstSet, secondSet);
        assertEquals(firstSet.hashCode(), secondSet.hashCode());
    }

    @Test
    void studentSetSupportsIteratorRemovalAndClear() {
        StudentSet<String> set = new StudentSet<>();
        set.add("Ada");
        set.add("Grace");

        Iterator<String> iterator = set.iterator();
        assertTrue(iterator.hasNext());
        String removed = iterator.next();
        iterator.remove();

        assertFalse(set.contains(removed));
        assertEquals(1, set.size());

        set.clear();
        assertTrue(set.isEmpty());
        assertEquals(0, set.size());
    }

    @Test
    void orderedByCategoryPriceAndIdSortsWithoutMutatingInputAndBreaksPriceTiesById() {
        List<CatalogItem> items = SampleData.items();
        List<CatalogItem> original = new ArrayList<>(items);

        List<CatalogItem> ordered = StudentWork.orderedByCategoryPriceAndId(items);

        assertEquals(List.of(7, 1, 2, 4, 3, 6, 5),
                ordered.stream().map(CatalogItem::id).toList());
        assertEquals(original, items);

        List<CatalogItem> tiedItems = List.of(
                new CatalogItem(2, "Second", "Accessories", new BigDecimal("10.00"), 1),
                new CatalogItem(1, "First", "Accessories", new BigDecimal("10.00"), 1));
        assertEquals(List.of(1, 2),
                StudentWork.orderedByCategoryPriceAndId(tiedItems).stream()
                        .map(CatalogItem::id)
                        .toList());
    }

    @Test
    void indexByIdUsingLoopIndexesItemsAndRejectsDuplicateIds() {
        List<CatalogItem> items = SampleData.items();
        Map<Integer, CatalogItem> index = StudentWork.indexByIdUsingLoop(items);

        assertEquals(items.size(), index.size());
        for (CatalogItem item : items) {
            assertEquals(item, index.get(item.id()));
        }

        CatalogItem duplicate = new CatalogItem(1, "Duplicate", "Accessories", new BigDecimal("1.00"), 1);
        assertThrows(IllegalStateException.class,
                () -> StudentWork.indexByIdUsingLoop(List.of(items.get(0), duplicate)));
    }
}