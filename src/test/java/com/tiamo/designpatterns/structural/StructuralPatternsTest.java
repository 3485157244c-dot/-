package com.tiamo.designpatterns.structural;

import com.tiamo.designpatterns.structural.adapter.Adapter;
import com.tiamo.designpatterns.structural.bridge.Bridge;
import com.tiamo.designpatterns.structural.composite.Composite;
import com.tiamo.designpatterns.structural.decorator.Decorator;
import com.tiamo.designpatterns.structural.facade.Facade;
import com.tiamo.designpatterns.structural.flyweight.Flyweight;
import com.tiamo.designpatterns.structural.proxy.Proxy;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;

class StructuralPatternsTest {
    @Test
    void adapterConvertsUsbChargingToTypeC() {
        Adapter.TypeC typeC = new Adapter.TypeCAdapter(new Adapter.UsbCharger());

        assertEquals("USB充电", typeC.charge());
    }

    @Test
    void bridgeSeparatesRemoteFromTheDeviceImplementation() {
        Bridge.Remote remote = new Bridge.Remote(new Bridge.Television());

        assertEquals("打开电视", remote.press());
    }

    @Test
    void compositeShowsFoldersAndFilesWithTheSameInterface() {
        Composite.Folder root = new Composite.Folder("根目录");
        root.add(new Composite.FileNode("readme.txt"));
        Composite.Folder src = new Composite.Folder("src");
        src.add(new Composite.FileNode("Main.java"));
        root.add(src);

        assertEquals(List.of("文件夹：根目录", "文件：readme.txt", "文件夹：src", "文件：Main.java"), root.show());
    }

    @Test
    void decoratorAddsMilkWithoutChangingCoffee() {
        Decorator.Coffee coffee = new Decorator.MilkCoffee(new Decorator.SimpleCoffee());

        assertEquals("咖啡+牛奶", coffee.name());
    }

    @Test
    void facadeStartsComputerThroughOneSimpleEntrance() {
        Facade.ComputerFacade computer = new Facade.ComputerFacade();

        assertEquals(List.of("CPU启动", "内存加载", "电脑启动完成"), computer.start());
    }

    @Test
    void flyweightReusesTheSameTreeType() {
        Flyweight.TreeFactory factory = new Flyweight.TreeFactory();

        Flyweight.Tree first = factory.getTree("松树");
        Flyweight.Tree second = factory.getTree("松树");

        assertSame(first, second);
        assertEquals(1, factory.cachedTypes());
    }

    @Test
    void proxyLoadsTheRealImageOnlyWhenItIsNeeded() {
        Proxy.ProxyImage image = new Proxy.ProxyImage();

        assertEquals(0, image.loadCount());
        assertEquals("显示图片", image.show());
        assertEquals(1, image.loadCount());
        assertEquals("显示图片", image.show());
        assertEquals(1, image.loadCount());
    }
}
