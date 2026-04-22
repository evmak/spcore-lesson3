package sorokin.dev;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import sorokin.dev.impl.FormalGreetingService;
import sorokin.dev.impl.FriendlyGreetingService;
import sorokin.dev.printer.GreetingPrinterConstructor;
import sorokin.dev.printer.GreetingPrinterField;
import sorokin.dev.printer.GreetingPrinterSetter;

public class Main {
    static void main() {
        ApplicationContext context =
                new AnnotationConfigApplicationContext(AppConfig.class);

        GreetingPrinterConstructor cPrinter = context.getBean(GreetingPrinterConstructor.class);
        cPrinter.greet("Паша");

        GreetingPrinterField fPrinter = context.getBean(GreetingPrinterField.class);
        fPrinter.greet("Паша");

        GreetingPrinterSetter sPrinter = context.getBean(GreetingPrinterSetter.class);
        sPrinter.greet("Паша");
    }
}
