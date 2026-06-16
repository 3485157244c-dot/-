package com.tiamo.designpatterns.behavioral.visitor;

public final class VisitorPattern {
    private VisitorPattern() {
    }

    public interface ComputerPart {
        String accept(Visitor visitor);
    }

    public interface Visitor {
        String visit(Keyboard keyboard);
    }

    public static final class Keyboard implements ComputerPart {
        @Override
        public String accept(Visitor visitor) {
            return visitor.visit(this);
        }
    }

    public static final class PriceVisitor implements Visitor {
        @Override
        public String visit(Keyboard keyboard) {
            return "键盘价格100元";
        }
    }
}
