package com.example.MyAwesomeMusicLibrary;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class MyAwesomeMusicLibraryApplication {

    public static void main(String[] args) {
        SpringApplication.run(MyAwesomeMusicLibraryApplication.class, args);
    }

}


// create docker image for database: docker compose -f compose.mymusiclibrary.yml up -d
// docker run -d --name mymusiclibrary -p 8080:80 postgres:17-alpine