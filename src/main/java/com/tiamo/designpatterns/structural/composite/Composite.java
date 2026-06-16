package com.tiamo.designpatterns.structural.composite;

import java.util.ArrayList;
import java.util.List;

public final class Composite {
    private Composite() {
    }

    public interface Component {
        List<String> show();
    }

    public static final class FileNode implements Component {
        private final String name;

        public FileNode(String name) {
            this.name = name;
        }

        @Override
        public List<String> show() {
            return List.of("文件：" + name);
        }
    }

    public static final class Folder implements Component {
        private final String name;
        private final List<Component> children = new ArrayList<>();

        public Folder(String name) {
            this.name = name;
        }

        public void add(Component component) {
            children.add(component);
        }

        @Override
        public List<String> show() {
            List<String> result = new ArrayList<>();
            result.add("文件夹：" + name);
            for (Component child : children) {
                result.addAll(child.show());
            }
            return result;
        }
    }
}
