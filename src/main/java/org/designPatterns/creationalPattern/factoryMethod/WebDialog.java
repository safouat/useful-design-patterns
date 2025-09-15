package org.designPatterns.creationalPattern.factoryMethod;
//subclasses
public class WebDialog extends Dialog{
    public Button createButton(){
        return new HtmlButton();
    }
}
