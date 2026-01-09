package es.fplumara.dam2.spring_demo.services;

import org.springframework.stereotype.Service;

@Service
public class HelloService {
    public String sayHello(){
        return "Hola desde el servicio";
    }
}
