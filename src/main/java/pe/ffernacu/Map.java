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
 * Map: transforma el valor de un flujo de datos a otro nuevo valor
 */
@Slf4j
@SpringBootApplication
public class Map implements CommandLineRunner {

    List<String> dishes = new ArrayList<>();

    private void m1map(){
        Flux<String> fx1 = Flux.fromIterable(dishes);
        fx1
                .map(String::toUpperCase)
                .subscribe(log::info);
    }
    private void m2map(){
        Flux<String> fx1 = Flux.fromIterable(dishes);
        Flux<String> fx2 = fx1.map(String::toUpperCase);
        fx2.subscribe(log::info);
    }

    @Override
    public void run(String... args) throws Exception {
        //setDishes();
        //m2map();
    }

    public void setDishes(){
        dishes.add("Pan el con chicharron");
        dishes.add("Tacos al pastor");
        dishes.add("Bandeja Paisa");
    }

    public static void main(String[] args) {
        SpringApplication.run(Map.class, args);
    }

}