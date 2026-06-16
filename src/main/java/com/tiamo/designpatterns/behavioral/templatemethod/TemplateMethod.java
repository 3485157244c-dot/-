package com.tiamo.designpatterns.behavioral.templatemethod;

import java.util.List;

public final class TemplateMethod {
    private TemplateMethod() {
    }

    public abstract static class Cook {
        public final List<String> cook() {
            return List.of(prepare(), fire(), finish());
        }

        protected abstract String prepare();

        protected abstract String fire();

        protected abstract String finish();
    }

    public static final class CookEgg extends Cook {
        @Override
        protected String prepare() {
            return "准备鸡蛋";
        }

        @Override
        protected String fire() {
            return "开始炒";
        }

        @Override
        protected String finish() {
            return "出锅";
        }
    }
}
