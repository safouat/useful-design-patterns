package org.designPatterns.creationalPattern.prototype;
//cloning an existing object field by field rather than it recreation
public abstract class Shape implements Cloneable {
    int x,y;
    String color;
    public Shape clone(){
        try {
            return (Shape) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }

    }

}
