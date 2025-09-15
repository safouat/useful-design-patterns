package org.designPatterns.creationalPattern.abstractFactory;

import org.designPatterns.creationalPattern.factoryMethod.Button;
import org.designPatterns.creationalPattern.factoryMethod.WinButton;

public class WinFactory implements UIFactory{
    public Button createButton(){ return new WinButton(); }
    public Checkbox createCheckbox(){ return new WinCheckbox(); }
}
