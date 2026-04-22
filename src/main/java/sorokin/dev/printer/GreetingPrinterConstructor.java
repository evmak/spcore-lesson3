package sorokin.dev.printer;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;
import sorokin.dev.GreetingService;

@Component
@Primary
public class GreetingPrinterConstructor {
    private final GreetingService service;

    public GreetingPrinterConstructor(
            @Qualifier("friendlyGreetingService") GreetingService service
    ) {
        this.service = service;
    }

    public void greet(String name) {
        System.out.println(this.service.greet(name));
    }
}
