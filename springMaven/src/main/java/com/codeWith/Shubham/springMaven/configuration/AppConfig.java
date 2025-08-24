package com.codeWith.Shubham.springMaven.configuration;


import com.codeWith.Shubham.springMaven.DB;
import com.codeWith.Shubham.springMaven.DevDB;
import com.codeWith.Shubham.springMaven.ProdDB;
import org.modelmapper.ModelMapper;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration // does object supply
public class AppConfig {

    @Bean
    @ConditionalOnProperty(name="project.mode", havingValue="development")
    public DB getDevDBBean(){
        //return new ProdDB();//by default, it's a Singleton
        return new DevDB(); //well it's still not loosely coupled
        // but better as this is the configuration file itself.
    }

    @Bean
    @ConditionalOnProperty(name="project.mode", havingValue="production")
    public DB getProDBBean(){
        return new ProdDB();
    }

    @Bean
    public ModelMapper getModelMapper(){
        return new ModelMapper();
    }
}
