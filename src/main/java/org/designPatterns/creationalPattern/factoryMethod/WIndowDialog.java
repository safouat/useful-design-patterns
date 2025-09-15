package org.designPatterns.creationalPattern.factoryMethod;
//subclasses
public class WIndowDialog extends Dialog{
    public Button createButton(){
        return new WinButton();
    }
}
