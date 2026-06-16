package com.tiamo.designpatterns.creational.prototype;

public final class Prototype {
    private Prototype() {
    }

    public static final class Sheep implements Cloneable {
        private final String name;

        public Sheep(String name) {
            this.name = name;
        }

        public String name() {
            return name;
        }

        public Sheep copy() {
            try {
                return (Sheep) clone();
            } catch (CloneNotSupportedException e) {
                throw new IllegalStateException("Sheep should always be cloneable.", e);
            }
        }

        @Override
        protected Object clone() throws CloneNotSupportedException {
            return super.clone();
        }
    }
}
