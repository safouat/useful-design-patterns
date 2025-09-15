package org.designPatterns.structuralPattern.decorator;

public abstract class DecoratorNotifier implements Notifier {
    protected final Notifier notifier;

    protected DecoratorNotifier(Notifier notifier) {
        this.notifier = notifier;
    }

    public void send(String msg){
        notifier.send(msg);
    }
}
