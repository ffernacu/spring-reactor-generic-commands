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
public class OnErrorMap implements CommandLineRunner {

    List<String> dishes = new ArrayList<>();

    public void m12Error(){
        Flux<String> fx1 = Flux.fromIterable(dishes);
        fx1
                .doOnNext(e -> {
                    throw new ArithmeticException("Arithmetic Exception");
                })
                .onErrorMap(e -> new Exception("Error: " + e.getMessage()))
                .subscribe(log::info);
    }

    public void Error2(){
        Flux<String> fx1 = Flux.fromIterable(dishes);
        fx1
                .doOnNext(e -> {
                    throw new ArithmeticException("Arithmetic Exception");
                })
                .onErrorReturn("ERROR!!!")
                .subscribe(log::info);
    }

    @Override
    public void run(String... args) throws Exception {
        //setDishes();
        //Error2();
    }

    public void setDishes(){
        dishes.add("Pan el con chicharron");
        dishes.add("Tacos al pastor");
        dishes.add("Bandeja Paisa");
    }

    public static void main(String[] args) {
        SpringApplication.run(OnErrorMap.class, args);
    }

}