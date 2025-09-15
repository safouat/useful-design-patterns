package org.designPatterns;

import org.designPatterns.creationalPattern.factoryMethod.Dialog;
import org.designPatterns.creationalPattern.factoryMethod.WIndowDialog;
import org.designPatterns.creationalPattern.factoryMethod.WebDialog;
import org.designPatterns.creationalPattern.prototype.Circle;
import org.designPatterns.creationalPattern.prototype.Shape;
import org.designPatterns.creationalPattern.singletton.Config;

public class Main {
    public static void main(String[] args) {
        Dialog d=new WebDialog();
        d.show();
        Dialog d1=new WIndowDialog();
        d1.show();
        Config config=Config.getInstance();
        System.out.println(config.getClass());

        Shape c=new Circle();
        Shape c1=c.clone();
        System.out.println(c.hashCode());
        System.out.println(c1.hashCode());

        System.out.println("Hello world!");
    }
}