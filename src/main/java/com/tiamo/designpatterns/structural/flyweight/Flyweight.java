package com.tiamo.designpatterns.structural.flyweight;

import java.util.HashMap;
import java.util.Map;

public final class Flyweight {
    private Flyweight() {
    }

    public static final class Tree {
        private final String type;

        private Tree(String type) {
            this.type = type;
        }
    }

    public static final class TreeFactory {
        private final Map<String, Tree> trees = new HashMap<>();

        public Tree getTree(String type) {
            return trees.computeIfAbsent(type, Tree::new);
        }

        public int cachedTypes() {
            return trees.size();
        }
    }
}
