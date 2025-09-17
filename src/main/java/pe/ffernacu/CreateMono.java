package pe.ffernacu;

import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

/**
 * Mono: es un flujo de datos de un solo elemento u objeto
 * suscribe: manipula el contenido mediante la suscripcion
 */
@Slf4j
@SpringBootApplication
public class CreateMono implements CommandLineRunner {

    /**
     * log::info: es una referencia a metodos
     */
    private void createStringMono(){
        Mono<String> m1 = Mono.just("Hello World!");
        m1.subscribe(log::info);
    }

    private void createIntegerMono2(){
        Mono<Integer> m1 = Mono.just(1);
        m1.subscribe(m -> log.info(String.valueOf(m)));
    }

    private void createBooleanMono(){
        Mono<Boolean> m1 = Mono.just(true);
        m1.subscribe(m -> log.info(String.valueOf(m)));
    }

    private void createDateMono(){
        Mono<LocalDateTime> m1 = Mono.just(LocalDateTime.now());
        m1.subscribe(m -> log.info(m.toString()));
    }

    private void createStringConsumeAndError(){
        Mono<String> m1 = Mono.just("Test");
        m1.subscribe(
                value -> {
                    log.info("valor: {}",value);
                    throw new RuntimeException();
                },
                error -> log.error("se lanzo un error: {}",error.getMessage()),
                () -> log.info("finally: {}","Suscribe Completed!")
        );
    }

    @Override
    public void run(String... args) throws Exception {
        //createStringConsumeAndError();
    }

    public static void main(String[] args) {
        SpringApplication.run(CreateMono.class, args);
    }

}