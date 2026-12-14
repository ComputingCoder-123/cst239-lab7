package edu.gcu.cst239.kabwe.elijah.lab7;

import java.util.List;

/**
 * Contains worked demonstration methods for collection and Stream concepts.
 */
public final class Tutorial {
    private Tutorial() {
    }

    /**
     * Demonstrates inherited {@link java.util.AbstractList} behavior over {@link ForwardingList}.
     */
    public static void demonstrateForwardingList() {
        List<String> names = new ForwardingList<>();
        names.add("Ada");
        names.add("Grace");
        names.add("Ada");
        names.add(1, "James");
        System.out.println("After additions: " + names);

        System.out.println("Contains Grace? " + names.contains("Grace"));
        System.out.println("First Ada: " + names.indexOf("Ada"));
        System.out.println("Last Ada: " + names.lastIndexOf("Ada"));

        boolean removed = names.remove("Ada");
        System.out.println("Removed Ada? " + removed);
        System.out.println("After removal: " + names);

        String previous = names.set(1, "Linus");
        System.out.println("Replaced " + previous + ": " + names);

        names.clear();
        System.out.println("After clear: size " + names.size());
    }
}
