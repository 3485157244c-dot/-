package com.tiamo.designpatterns.behavioral;

import com.tiamo.designpatterns.behavioral.chain.ChainOfResponsibility;
import com.tiamo.designpatterns.behavioral.command.CommandPattern;
import com.tiamo.designpatterns.behavioral.interpreter.Interpreter;
import com.tiamo.designpatterns.behavioral.iterator.IteratorPattern;
import com.tiamo.designpatterns.behavioral.mediator.Mediator;
import com.tiamo.designpatterns.behavioral.memento.MementoPattern;
import com.tiamo.designpatterns.behavioral.observer.ObserverPattern;
import com.tiamo.designpatterns.behavioral.state.StatePattern;
import com.tiamo.designpatterns.behavioral.strategy.StrategyPattern;
import com.tiamo.designpatterns.behavioral.templatemethod.TemplateMethod;
import com.tiamo.designpatterns.behavioral.visitor.VisitorPattern;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class BehavioralPatternsTest {
    @Test
    void chainPassesRequestsUntilOneHandlerCanProcessThem() {
        ChainOfResponsibility.Handler first = new ChainOfResponsibility.AHandler();
        ChainOfResponsibility.Handler second = new ChainOfResponsibility.BHandler();
        first.setNext(second);

        assertEquals("A处理", first.handle(1));
        assertEquals("B处理", first.handle(2));
        assertEquals("无人处理", new ChainOfResponsibility.AHandler().handle(2));
    }

    @Test
    void commandWrapsALightRequestAsAnObject() {
        CommandPattern.Light light = new CommandPattern.Light();
        CommandPattern.Command command = new CommandPattern.LightOnCommand(light);

        assertEquals("开灯", command.execute());
        assertTrue(light.isOn());
    }

    @Test
    void interpreterEvaluatesAnExpressionTree() {
        Interpreter.Expression expression = new Interpreter.AddExpression(
                new Interpreter.NumberExpression(2),
                new Interpreter.NumberExpression(3)
        );

        assertEquals(5, expression.interpret());
    }

    @Test
    void iteratorVisitsNamesInOrderWithoutExposingStorage() {
        IteratorPattern.NameCollection names = new IteratorPattern.NameCollection("张三", "李四");

        Iterator<String> iterator = names.iterator();
        List<String> actual = new ArrayList<>();
        while (iterator.hasNext()) {
            actual.add(iterator.next());
        }

        assertEquals(List.of("张三", "李四"), actual);
    }

    @Test
    void mediatorRoutesMessagesThroughTheChatRoom() {
        Mediator.ChatRoom room = new Mediator.ChatRoom();
        Mediator.User user = new Mediator.User("张三", room);

        assertEquals("张三说：你好", user.send("你好"));
        assertEquals(List.of("张三说：你好"), room.history());
    }

    @Test
    void mementoRestoresEditorContent() {
        MementoPattern.Editor editor = new MementoPattern.Editor();
        editor.setContent("第一版");
        MementoPattern.Editor.Memento saved = editor.save();
        editor.setContent("第二版");

        editor.restore(saved);

        assertEquals("第一版", editor.content());
    }

    @Test
    void observerNotifiesEverySubscriber() {
        ObserverPattern.Subject subject = new ObserverPattern.Subject();
        ObserverPattern.User zhangSan = new ObserverPattern.User("张三");
        ObserverPattern.User liSi = new ObserverPattern.User("李四");
        subject.add(zhangSan);
        subject.add(liSi);

        subject.notifyAllObservers("更新了");

        assertEquals(List.of("张三收到：更新了"), zhangSan.messages());
        assertEquals(List.of("李四收到：更新了"), liSi.messages());
    }

    @Test
    void stateChangesDoorBehavior() {
        StatePattern.Door door = new StatePattern.Door();

        assertThrows(IllegalStateException.class, door::action);

        door.setState(new StatePattern.OpenState());
        assertEquals("开门状态", door.action());
        door.setState(new StatePattern.CloseState());
        assertEquals("关门状态", door.action());
    }

    @Test
    void strategySwapsPaymentAlgorithms() {
        assertEquals("支付宝支付", new StrategyPattern.Order(new StrategyPattern.AliPay()).pay());
        assertEquals("微信支付", new StrategyPattern.Order(new StrategyPattern.WeChatPay()).pay());
    }

    @Test
    void templateMethodKeepsTheCookingFlowInTheBaseClass() {
        TemplateMethod.Cook cook = new TemplateMethod.CookEgg();

        assertEquals(List.of("准备鸡蛋", "开始炒", "出锅"), cook.cook());
    }

    @Test
    void visitorAddsAnOperationWithoutChangingThePart() {
        VisitorPattern.ComputerPart keyboard = new VisitorPattern.Keyboard();

        assertEquals("键盘价格100元", keyboard.accept(new VisitorPattern.PriceVisitor()));
    }
}
