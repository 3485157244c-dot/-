# Design Patterns Java

这个仓库用 Java 17 和 Maven 实现了 Word 文档中的 23 个设计模式示例，并为每个模式提供了 JUnit 5 测试。

## 运行

```powershell
mvn test
```

## 项目结构

```text
src/main/java/com/tiamo/designpatterns
  creational/   创建型模式
  structural/   结构型模式
  behavioral/   行为型模式

src/test/java/com/tiamo/designpatterns
  creational/CreationalPatternsTest.java
  structural/StructuralPatternsTest.java
  behavioral/BehavioralPatternsTest.java
```

## 已实现模式

创建型模式：

- 单例模式
- 工厂方法模式
- 抽象工厂模式
- 建造者模式
- 原型模式

结构型模式：

- 适配器模式
- 桥接模式
- 组合模式
- 装饰器模式
- 外观模式
- 享元模式
- 代理模式

行为型模式：

- 责任链模式
- 命令模式
- 解释器模式
- 迭代器模式
- 中介者模式
- 备忘录模式
- 观察者模式
- 状态模式
- 策略模式
- 模板方法模式
- 访问者模式

## 说明

示例保留了原文档的学习取向，但把 `System.out.println` 改成了可测试的返回值。这样每个模式既能看清角色关系，也能通过自动化测试验证核心行为。
