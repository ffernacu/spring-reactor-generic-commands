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
 * Flux: es un flujo de datos variso elementos u objetos
 */
@Slf4j
@SpringBootApplication
public class CreateFlux implements CommandLineRunner {
    List<String> dishes = new ArrayList<>();
    List<Integer> dishesId = new ArrayList<>();

    private void createFlux(){
        Flux<String> fx = Flux.fromIterable(dishes);
        fx.subscribe(log::info);
    }

    /**
     * collectList(): retorna un Mono de List
     */
    private void createFluxToMono(){
        Flux<String> fx = Flux.fromIterable(dishes);
        fx.collectList().subscribe(list -> log.info(list.toString()));
    }

    private void createIntegerFlux(){
        Flux<Integer> fx = Flux.fromIterable(dishesId);
        fx.subscribe(f -> log.info("{}",f.toString())
        );
    }


    @Override
    public void run(String... args) throws Exception {
        //setDishes();
        //createIntegerFlux();
    }

    public void setDishes(){
        dishes.add("Pan el con chicharron");
        dishes.add("Tacos al pastor");
        dishes.add("Bandeja Paisa");

        dishesId.add(1);
        dishesId.add(2);
        dishesId.add(3);
    }

    public static void main(String[] args) {
        SpringApplication.run(CreateFlux.class, args);
    }

}