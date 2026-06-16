package com.tiamo.designpatterns.behavioral.mediator;

import java.util.ArrayList;
import java.util.List;

public final class Mediator {
    private Mediator() {
    }

    public static final class ChatRoom {
        private final List<String> history = new ArrayList<>();

        public String send(String name, String message) {
            String line = name + "说：" + message;
            history.add(line);
            return line;
        }

        public List<String> history() {
            return List.copyOf(history);
        }
    }

    public static final class User {
        private final String name;
        private final ChatRoom room;

        public User(String name, ChatRoom room) {
            this.name = name;
            this.room = room;
        }

        public String send(String message) {
            return room.send(name, message);
        }
    }
}
