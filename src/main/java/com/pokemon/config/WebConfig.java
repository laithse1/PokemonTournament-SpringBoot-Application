package com.pokemon.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.ViewControllerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

	@Override
	public void addViewControllers(ViewControllerRegistry registry) {
	    registry.addViewController("/{spring:[a-zA-Z0-9]+}")
	            .setViewName("forward:/index.html");
	    registry.addViewController("/{spring:[a-zA-Z0-9]+}/**")
	            .setViewName("forward:/index.html");
	    // Exclude API routes from being forwarded
	    registry.addViewController("/api/**").setViewName(null);
	}


    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/api/**")
                .allowedOrigins("http://localhost:3000", "http://localhost:80", "http://localhost") // React dev server (I had to add http://localhost for the Docker container - Brian)
                .allowedMethods("GET", "POST", "PUT", "DELETE")
                .allowedHeaders("*");
    }
}
