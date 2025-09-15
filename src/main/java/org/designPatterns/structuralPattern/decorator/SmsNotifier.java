package org.designPatterns.structuralPattern.decorator;

public class SmsNotifier extends DecoratorNotifier{
    protected SmsNotifier(Notifier notifier) {
        super(notifier);
    }
    @Override
    public void send(String msg) {
      super.send(msg);
      System.out.println(msg);
    }
}
