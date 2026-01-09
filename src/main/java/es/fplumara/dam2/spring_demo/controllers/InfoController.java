package es.fplumara.dam2.spring_demo.controllers;

import es.fplumara.dam2.spring_demo.domain.Appinfo;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class InfoController {

    private final Appinfo appinfo;

    public InfoController(@Qualifier("devInfo") Appinfo appinfo){
        this.appinfo=appinfo;
    }

    @GetMapping("/info")
    public Appinfo info(){
        return appinfo;
    }

}
