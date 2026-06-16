package com.tiamo.designpatterns.creational.builder;

public final class Computer {
    private final String cpu;
    private final String memory;

    private Computer(Builder builder) {
        this.cpu = builder.cpu;
        this.memory = builder.memory;
    }

    public static Builder builder() {
        return new Builder();
    }

    public String cpu() {
        return cpu;
    }

    public String memory() {
        return memory;
    }

    public String description() {
        return "Computer{cpu='" + cpu + "', memory='" + memory + "'}";
    }

    public static final class Builder {
        private String cpu;
        private String memory;

        public Builder cpu(String cpu) {
            this.cpu = cpu;
            return this;
        }

        public Builder memory(String memory) {
            this.memory = memory;
            return this;
        }

        public Computer build() {
            return new Computer(this);
        }
    }
}
