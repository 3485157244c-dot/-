package com.tiamo.designpatterns.structural.proxy;

public final class Proxy {
    private Proxy() {
    }

    public interface Image {
        String show();
    }

    public static final class RealImage implements Image {
        @Override
        public String show() {
            return "显示图片";
        }
    }

    public static final class ProxyImage implements Image {
        private RealImage image;
        private int loadCount;

        @Override
        public String show() {
            if (image == null) {
                image = new RealImage();
                loadCount++;
            }
            return image.show();
        }

        public int loadCount() {
            return loadCount;
        }
    }
}
