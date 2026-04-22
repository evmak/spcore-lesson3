package sorokin.dev.impl;

import org.springframework.stereotype.Component;
import sorokin.dev.GreetingService;

@Component
public class FriendlyGreetingService implements GreetingService {
    @Override
    public String greet(String name) {
        return "Наше вам дружелюбное, " + name;
    }
}
