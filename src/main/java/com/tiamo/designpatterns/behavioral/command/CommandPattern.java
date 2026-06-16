package com.tiamo.designpatterns.behavioral.command;

public final class CommandPattern {
    private CommandPattern() {
    }

    public interface Command {
        String execute();
    }

    public static final class Light {
        private boolean on;

        public String on() {
            on = true;
            return "开灯";
        }

        public boolean isOn() {
            return on;
        }
    }

    public static final class LightOnCommand implements Command {
        private final Light light;

        public LightOnCommand(Light light) {
            this.light = light;
        }

        @Override
        public String execute() {
            return light.on();
        }
    }
}
