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

@Slf4j
@SpringBootApplication
public class DefaultIfEmpty implements CommandLineRunner {

    List<String> dishes = new ArrayList<>();

    /**
     * devuevle un flujo alterno si no cumple el map por valor vacio
     */
    public void defaultIfEmpty(){
        //dishes = new ArrayList<>();
        Flux<String> fx1 = Flux.fromIterable(dishes); //Flux.empty(); /Mono.empty();
        fx1.map(String::toUpperCase)
                .filter(e -> e.startsWith("PAN"))
                .defaultIfEmpty("EMPTY FLUX")
                .subscribe(log::info);
    }

    /**
     * devuelve un flujo alterno si no cumple el predicado de validacion
     */
    public void defaultIfEmpty2(){
        //dishes = new ArrayList<>();
        Flux<String> fx1 = Flux.fromIterable(dishes); //Flux.empty(); /Mono.empty();
        fx1.map(String::toUpperCase)
                .filter(e -> e.startsWith("CAMOTE"))
                .defaultIfEmpty("EMPTY FLUX")
                .subscribe(log::info);
    }

    @Override
    public void run(String... args) throws Exception {
//        setDishes();
//        defaultIfEmpty2();
    }

    public void setDishes(){
        dishes.add("Pan el con chicharron");
        dishes.add("Tacos al pastor");
        dishes.add("Bandeja Paisa");
    }

    public static void main(String[] args) {
        SpringApplication.run(DefaultIfEmpty.class, args);
    }

}