package org.example;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class HelloService {
    private String message = "Hi from Component";

    public void sayHello(){
        System.out.println("Message: "+message);
    }
}
