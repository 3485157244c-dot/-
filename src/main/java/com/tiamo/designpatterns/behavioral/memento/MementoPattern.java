package com.tiamo.designpatterns.behavioral.memento;

public final class MementoPattern {
    private MementoPattern() {
    }

    public static final class Editor {
        private String content = "";

        public void setContent(String content) {
            this.content = content;
        }

        public String content() {
            return content;
        }

        public Memento save() {
            return new Memento(content);
        }

        public void restore(Memento memento) {
            content = memento.content;
        }

        public static final class Memento {
            private final String content;

            private Memento(String content) {
                this.content = content;
            }
        }
    }
}
