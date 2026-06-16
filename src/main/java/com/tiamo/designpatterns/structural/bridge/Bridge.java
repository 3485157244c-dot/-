package com.tiamo.designpatterns.structural.bridge;

public final class Bridge {
    private Bridge() {
    }

    public interface Device {
        String open();
    }

    public static final class Television implements Device {
        @Override
        public String open() {
            return "打开电视";
        }
    }

    public static final class Remote {
        private final Device device;

        public Remote(Device device) {
            this.device = device;
        }

        public String press() {
            return device.open();
        }
    }
}
