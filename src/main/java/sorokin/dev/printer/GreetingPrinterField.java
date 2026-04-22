package sorokin.dev.printer;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import sorokin.dev.GreetingService;

@Component
public class GreetingPrinterField {
    @Autowired
    private GreetingService service;

    public void greet(String name) {
        System.out.println(this.service.greet(name));
    }
}
