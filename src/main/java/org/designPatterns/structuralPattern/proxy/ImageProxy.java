package org.designPatterns.structuralPattern.proxy;
//proxy delegate real subject
public class ImageProxy implements Image {
    private Realmage image;
    private final String path;


    public ImageProxy(String path) {
        this.path = path;
    }

    public void display(){
       if (image == null) image = new Realmage(path);   // lazy init
        image.display();
    }
}
