package com.tiamo.designpatterns.creational;

import com.tiamo.designpatterns.creational.abstractfactory.AbstractFactory;
import com.tiamo.designpatterns.creational.builder.Computer;
import com.tiamo.designpatterns.creational.factorymethod.FactoryMethod;
import com.tiamo.designpatterns.creational.prototype.Prototype;
import com.tiamo.designpatterns.creational.singleton.Singleton;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertSame;

class CreationalPatternsTest {
    @Test
    void singletonAlwaysReturnsTheSameInstance() {
        Singleton first = Singleton.getInstance();
        Singleton second = Singleton.getInstance();

        assertSame(first, second);
    }

    @Test
    void factoryMethodLetsTheFactoryChooseTheProduct() {
        FactoryMethod.Factory factory = new FactoryMethod.PhoneFactory();

        FactoryMethod.Product product = factory.create();

        assertEquals("使用手机", product.use());
    }

    @Test
    void abstractFactoryCreatesRelatedGuiProducts() {
        AbstractFactory.GUIFactory factory = new AbstractFactory.WindowsFactory();

        assertEquals("Windows按钮", factory.createButton().click());
        assertEquals("Windows输入框", factory.createTextBox().input());
    }

    @Test
    void builderCreatesComputerStepByStep() {
        Computer computer = Computer.builder()
                .cpu("i7")
                .memory("16GB")
                .build();

        assertEquals("i7", computer.cpu());
        assertEquals("16GB", computer.memory());
        assertEquals("Computer{cpu='i7', memory='16GB'}", computer.description());
    }

    @Test
    void prototypeCopiesAnExistingObject() {
        Prototype.Sheep original = new Prototype.Sheep("多莉");

        Prototype.Sheep copy = original.copy();

        assertNotSame(original, copy);
        assertEquals("多莉", copy.name());
    }
}
