package com.tiamo.designpatterns.creational.factorymethod;

public final class FactoryMethod {
    private FactoryMethod() {
    }

    public interface Product {
        String use();
    }

    public interface Factory {
        Product create();
    }

    public static final class Phone implements Product {
        @Override
        public String use() {
            return "使用手机";
        }
    }

    public static final class PhoneFactory implements Factory {
        @Override
        public Product create() {
            return new Phone();
        }
    }
}
