package org.designPatterns.structuralPattern.proxy;
//real subject
public class Realmage implements Image{
    private final String path;

    public Realmage(String path) {
        this.path = path;
    }

    private void loadFromDisk(){ System.out.println("Loading "+path); }
    public void display(){ System.out.println("Showing "+path); }
}
