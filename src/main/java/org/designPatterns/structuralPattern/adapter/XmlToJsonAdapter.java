package org.designPatterns.structuralPattern.adapter;

public class XmlToJsonAdapter implements JsonReader {
    private final XmlService svc;
    XmlToJsonAdapter(XmlService svc){ this.svc = svc; }
    @Override
    public String readJson(){
        String xml = svc.fetchXml();
        return "{\"xml\":\"" + xml.replace("\"","\\\"") + "\"}";
    }
}
