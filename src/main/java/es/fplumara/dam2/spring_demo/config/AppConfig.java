package es.fplumara.dam2.spring_demo.config;

import es.fplumara.dam2.spring_demo.domain.Appinfo;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Profile;

@Configuration
public class AppConfig {
    @Bean
    @Profile("dev")
    public Appinfo devInfo(){
        return new Appinfo("App dev" , "0.1");
    }

    @Bean
    @Profile("prod")
    public Appinfo prodInfo(){
        return new Appinfo("App Prod" , "2.0.0");
    }
}
