package com.tiamo.designpatterns.behavioral.chain;

public final class ChainOfResponsibility {
    private ChainOfResponsibility() {
    }

    public abstract static class Handler {
        private Handler next;

        public void setNext(Handler next) {
            this.next = next;
        }

        public String handle(int level) {
            String result = doHandle(level);
            if (result != null) {
                return result;
            }
            return next == null ? "无人处理" : next.handle(level);
        }

        protected abstract String doHandle(int level);
    }

    public static final class AHandler extends Handler {
        @Override
        protected String doHandle(int level) {
            return level <= 1 ? "A处理" : null;
        }
    }

    public static final class BHandler extends Handler {
        @Override
        protected String doHandle(int level) {
            return "B处理";
        }
    }
}
