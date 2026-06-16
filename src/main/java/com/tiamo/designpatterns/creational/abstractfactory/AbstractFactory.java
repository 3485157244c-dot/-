package com.tiamo.designpatterns.creational.abstractfactory;

public final class AbstractFactory {
    private AbstractFactory() {
    }

    public interface Button {
        String click();
    }

    public interface TextBox {
        String input();
    }

    public interface GUIFactory {
        Button createButton();

        TextBox createTextBox();
    }

    public static final class WindowsButton implements Button {
        @Override
        public String click() {
            return "Windows按钮";
        }
    }

    public static final class WindowsTextBox implements TextBox {
        @Override
        public String input() {
            return "Windows输入框";
        }
    }

    public static final class WindowsFactory implements GUIFactory {
        @Override
        public Button createButton() {
            return new WindowsButton();
        }

        @Override
        public TextBox createTextBox() {
            return new WindowsTextBox();
        }
    }
}
