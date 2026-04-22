package sorokin.dev.printer;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import sorokin.dev.GreetingService;

@Component
public class GreetingPrinterSetter {
    private GreetingService service;

    public GreetingPrinterSetter() {
    }

    @Autowired
    public void setGreetingService(GreetingService service) {
        this.service = service;
    }

    public void greet(String name) {
        System.out.println(this.service.greet(name));
    }
}
