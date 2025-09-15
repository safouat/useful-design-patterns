package org.designPatterns.creationalPattern.factoryMethod;
//lets subclasses to chose which concrete product to create
public abstract class Dialog {
    public void show(){
        Button b=createButton();
        b.render();
    }
    protected abstract Button createButton(); //factory method
}
