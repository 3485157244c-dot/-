package com.tiamo.designpatterns.behavioral.state;

public final class StatePattern {
    private StatePattern() {
    }

    public interface State {
        String handle();
    }

    public static final class OpenState implements State {
        @Override
        public String handle() {
            return "开门状态";
        }
    }

    public static final class CloseState implements State {
        @Override
        public String handle() {
            return "关门状态";
        }
    }

    public static final class Door {
        private State state;

        public void setState(State state) {
            this.state = state;
        }

        public String action() {
            if (state == null) {
                throw new IllegalStateException("Door state has not been set.");
            }
            return state.handle();
        }
    }
}
