package com.tiamo.designpatterns.behavioral.observer;

import java.util.ArrayList;
import java.util.List;

public final class ObserverPattern {
    private ObserverPattern() {
    }

    public interface Observer {
        void update(String message);
    }

    public static final class User implements Observer {
        private final String name;
        private final List<String> messages = new ArrayList<>();

        public User(String name) {
            this.name = name;
        }

        @Override
        public void update(String message) {
            messages.add(name + "收到：" + message);
        }

        public List<String> messages() {
            return List.copyOf(messages);
        }
    }

    public static final class Subject {
        private final List<Observer> observers = new ArrayList<>();

        public void add(Observer observer) {
            observers.add(observer);
        }

        public void notifyAllObservers(String message) {
            for (Observer observer : observers) {
                observer.update(message);
            }
        }
    }
}
