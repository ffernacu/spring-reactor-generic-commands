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
 * FlatMap: operador de transformacion que nos devuelve el contenido de un tipo de dato reactivo de origen service
 */
@Slf4j
@SpringBootApplication
public class FlatMap implements CommandLineRunner {

    List<String> dishes = new ArrayList<>();

    private void m3flatMap(){
        Mono.just("jaime").map(x -> 34).subscribe(e -> log.info("Data: " + e));
        Mono.just("jaime").map(x -> Mono.just(34)).subscribe(e -> log.info("Data: " + e));
        Mono.just("jaime").flatMap(x -> Mono.just(34)).subscribe(e -> log.info("Data: " + e));
    }

    @Override
    public void run(String... args) throws Exception {
        //setDishes();
        //m3flatMap();
    }

    public void setDishes(){
        dishes.add("Pan el con chicharron");
        dishes.add("Tacos al pastor");
        dishes.add("Bandeja Paisa");
    }

    public static void main(String[] args) {
        SpringApplication.run(FlatMap.class, args);
    }

}