package com.tiamo.designpatterns.behavioral.iterator;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

public final class IteratorPattern {
    private IteratorPattern() {
    }

    public static final class NameCollection implements Iterable<String> {
        private final List<String> names;

        public NameCollection(String... names) {
            this.names = List.copyOf(Arrays.asList(names));
        }

        @Override
        public Iterator<String> iterator() {
            return names.iterator();
        }
    }
}
