package org.designPatterns.structuralPattern.decorator;

public class EmailNotifier extends DecoratorNotifier{

    protected EmailNotifier(Notifier notifier) {
        super(notifier);
    }

    public void send(String msg){
        super.send(msg);
        System.out.println("Email: " + msg);
    }
}
