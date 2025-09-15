package org.designPatterns.creationalPattern.abstractFactory;

import org.designPatterns.creationalPattern.factoryMethod.Button;

//we create a families of related object that must works together .(FAMILY OF FACTORY METHODS)
public interface UIFactory {
    Button createButton(); // FATCORY METHOD
    Checkbox createCheckbox(); //FACTORY METHOD
}
