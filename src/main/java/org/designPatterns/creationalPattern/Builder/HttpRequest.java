package org.designPatterns.creationalPattern.Builder;

public class HttpRequest {
    private final String method, url, body; final int timeout;

    private HttpRequest(Builder b) {
        this.method=b.method;
        this.url=b.url;
        this.body=b.body;
        this.timeout=b.timeout;
    }
    static class Builder{
        private String method;
        private String url;
        private String body; int timeout;

        Builder(String method, String url, String body, int timeout) {
            this.method = method;
            this.url = url;
            this.body = body;
            this.timeout = timeout;
        }

        Builder method(String m){
            this.method=m;
            return this;
        }
        Builder url(String u){
            this.url=u;
            return this;

        }
        Builder body(String b){
           this.body=b;
           return this;
        }
        Builder timeout(int timeout){
           this.timeout=timeout;
           return this;
        }
        HttpRequest build(){
            return new HttpRequest(this);
        }

    }
}
