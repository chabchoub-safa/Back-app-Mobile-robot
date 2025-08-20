package com.example.gestion.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

//@Configuration
//public class CorsConfig implements WebMvcConfigurer {

  //  @Override
  //  public void addCorsMappings(CorsRegistry registry) {
   //     registry.addMapping("/**")
    //            .allowedOrigins(
   //                     "http://localhost:8100",        // navigateur local
     //                   "http://192.168.8.106:8100",    // téléphone sur le même réseau
       //                 "capacitor://localhost",        // app Android/Ionic
         //               "http://localhost"              // fallback
           //     )
             //   .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS")
               // .allowedHeaders("*")
                //.allowCredentials(true); // Autorise token/cookie
    //}
//}
  @Configuration
  public class CorsConfig implements WebMvcConfigurer {

      @Override
      public void addCorsMappings(CorsRegistry registry) {
          registry.addMapping("/**")
                  //.allowedOrigins("http://localhost:8100")
                  .allowedOriginPatterns("*")
                  .allowedMethods("*")
                  .allowedHeaders("*")
                  .allowCredentials(true);
      }
  }
