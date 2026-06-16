package com.tiamo.designpatterns.behavioral.strategy;

public final class StrategyPattern {
    private StrategyPattern() {
    }

    public interface PayStrategy {
        String pay();
    }

    public static final class AliPay implements PayStrategy {
        @Override
        public String pay() {
            return "支付宝支付";
        }
    }

    public static final class WeChatPay implements PayStrategy {
        @Override
        public String pay() {
            return "微信支付";
        }
    }

    public static final class Order {
        private final PayStrategy strategy;

        public Order(PayStrategy strategy) {
            this.strategy = strategy;
        }

        public String pay() {
            return strategy.pay();
        }
    }
}
