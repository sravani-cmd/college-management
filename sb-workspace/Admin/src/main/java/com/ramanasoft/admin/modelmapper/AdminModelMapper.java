package com.ramanasoft.admin.modelmapper;

import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AdminModelMapper {

	 @Bean(name = "AdminModelMapper")
	    public ModelMapper adminModelMapper() {
	        return new ModelMapper();
    }
}
