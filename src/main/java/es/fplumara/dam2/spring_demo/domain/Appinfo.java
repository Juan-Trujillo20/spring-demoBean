package es.fplumara.dam2.spring_demo.domain;

public class Appinfo {
    private final String appName;
    private final String version;

    public Appinfo(String appName,String version){
        this.appName=appName;
        this.version=version;
    }

    public String getAppName(){ return appName;}
    public String getVersion () {return version;}
}
