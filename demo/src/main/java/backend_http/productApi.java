package backend_http;

import backend_http.API.Controller;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// siempre tiene que especificar el springboot aplication
@SpringBootApplication
public class productApi {
    public static void main(String[] args){
        SpringApplication.run(productApi.class,args);
    }
}
