package pe.ffernacu;

import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

/**
 * doOnNext: para vizualizar resultados y saber que sucede elemento por elemento
 */
@Slf4j
@SpringBootApplication
public class DoOnNext implements CommandLineRunner {

    List<String> dishes = new ArrayList<>();

    /**
     * doOnNext: va antes del suscribe, despues del suscribe solo acepta contextos disposable
     */
    private void m1doOnNext(){
        Flux<String> fx = Flux.fromIterable(dishes);
        fx
                .doOnNext(x -> log.info("Element: " + x))
                .subscribe();
    }

    private void m2DoOnNext(){
        Flux<String> names = Flux.just("Alice", "Bob", "Charlie")
                .doOnNext(name -> System.out.println("Processing name: " + name)) // Side-effect: print each name
                .map(String::toUpperCase) // Transform names to uppercase
                .doOnNext(upperCaseName -> System.out.println("Transformed name: " + upperCaseName)); // Another side-effect

        names.subscribe(
                finalName -> System.out.println("Final emitted name: " + finalName), // onNext consumer
                error -> System.err.println("Error: " + error), // onError consumer
                () -> System.out.println("Sequence complete.") // onComplete runnable
        );
    }

    @Override
    public void run(String... args) throws Exception {
        //setDishes();
        //m2DoOnNext();
    }

    public void setDishes(){
        dishes.add("Pan el con chicharron");
        dishes.add("Tacos al pastor");
        dishes.add("Bandeja Paisa");
    }

    public static void main(String[] args) {
        SpringApplication.run(DoOnNext.class, args);
    }

}