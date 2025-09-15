package org.designPatterns.creationalPattern.singletton;
//singletton:One global instance; controlled access.
public class Config {
    private static Config instance;
    private Config(){}
    public static Config getInstance(){
        if(instance==null){
            instance=new Config();
        }
        return instance;
    }
}
