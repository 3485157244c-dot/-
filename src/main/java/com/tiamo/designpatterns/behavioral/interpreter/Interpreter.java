package com.tiamo.designpatterns.behavioral.interpreter;

public final class Interpreter {
    private Interpreter() {
    }

    public interface Expression {
        int interpret();
    }

    public static final class NumberExpression implements Expression {
        private final int number;

        public NumberExpression(int number) {
            this.number = number;
        }

        @Override
        public int interpret() {
            return number;
        }
    }

    public static final class AddExpression implements Expression {
        private final Expression left;
        private final Expression right;

        public AddExpression(Expression left, Expression right) {
            this.left = left;
            this.right = right;
        }

        @Override
        public int interpret() {
            return left.interpret() + right.interpret();
        }
    }
}
