package sorokin.dev.impl;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;
import sorokin.dev.GreetingService;

@Component
@Primary
public class FormalGreetingService implements GreetingService {
    @Override
    public String greet(String name) {
        return "Привествуем вас, " + name;
    }
}
