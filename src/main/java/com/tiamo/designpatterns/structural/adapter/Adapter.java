package com.tiamo.designpatterns.structural.adapter;

public final class Adapter {
    private Adapter() {
    }

    public interface TypeC {
        String charge();
    }

    public static final class UsbCharger {
        public String usbCharge() {
            return "USB充电";
        }
    }

    public static final class TypeCAdapter implements TypeC {
        private final UsbCharger usbCharger;

        public TypeCAdapter(UsbCharger usbCharger) {
            this.usbCharger = usbCharger;
        }

        @Override
        public String charge() {
            return usbCharger.usbCharge();
        }
    }
}
