package org.designPatterns.creationalPattern.abstractFactory;

import org.designPatterns.creationalPattern.factoryMethod.Button;
import org.designPatterns.creationalPattern.factoryMethod.HtmlButton;

public class MacFactory {
    public Button createButton(){
        return new HtmlButton();
    }
    public Checkbox createCheckbox(){
        return new MacCheckbox();
    }
}
