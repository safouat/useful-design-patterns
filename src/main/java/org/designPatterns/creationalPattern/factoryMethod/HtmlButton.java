package org.designPatterns.creationalPattern.factoryMethod;
//concrete product
public class HtmlButton implements Button {
    public void render(){
        System.out.println("this is a web button");
    }
}
