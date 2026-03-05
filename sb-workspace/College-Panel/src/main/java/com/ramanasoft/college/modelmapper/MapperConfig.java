package com.ramanasoft.college.modelmapper;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class MapperConfig {

	 @Bean(name = "MapperConfig")
	    public MapperConfig mapperConfig() {
	        return new MapperConfig();
    }
}
