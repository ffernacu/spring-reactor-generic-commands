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
 * Take: devuelve los valores deacuerdo al parametros ingresado
 */
@Slf4j
@SpringBootApplication
public class Take implements CommandLineRunner {

    List<String> dishes = new ArrayList<>();

    /**
     * devuelve los n primeros valores
     */
    public void take(){
        Flux<String> fx1 = Flux.fromIterable(dishes);
        fx1.take(10).subscribe(log::info);
    }

    /**
     * devuevle los n finales valores
     */
    public void takeLast() {
        Flux<String> fx1 = Flux.fromIterable(dishes);
        fx1.takeLast(2).subscribe(log::info);
    }

    @Override
    public void run(String... args) throws Exception {
//        setDishes();
//        takeLast();
    }

    public void setDishes(){
        dishes.add("Pan con chicharron");
        dishes.add("Tacos al pastor");
        dishes.add("Bandeja Paisa");
    }

    public static void main(String[] args) {
        SpringApplication.run(Take.class, args);
    }

}