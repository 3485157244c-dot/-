package com.tiamo.designpatterns.structural.facade;

import java.util.List;

public final class Facade {
    private Facade() {
    }

    public static final class CPU {
        public String start() {
            return "CPU启动";
        }
    }

    public static final class Memory {
        public String load() {
            return "内存加载";
        }
    }

    public static final class ComputerFacade {
        private final CPU cpu = new CPU();
        private final Memory memory = new Memory();

        public List<String> start() {
            return List.of(cpu.start(), memory.load(), "电脑启动完成");
        }
    }
}
