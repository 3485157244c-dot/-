package com.tiamo.designpatterns.structural.decorator;

public final class Decorator {
    private Decorator() {
    }

    public interface Coffee {
        String name();
    }

    public static final class SimpleCoffee implements Coffee {
        @Override
        public String name() {
            return "咖啡";
        }
    }

    public static final class MilkCoffee implements Coffee {
        private final Coffee coffee;

        public MilkCoffee(Coffee coffee) {
            this.coffee = coffee;
        }

        @Override
        public String name() {
            return coffee.name() + "+牛奶";
        }
    }
}
