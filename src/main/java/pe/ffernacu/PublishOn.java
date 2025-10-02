package pe.ffernacu;

import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import reactor.core.publisher.Flux;
import reactor.core.scheduler.Schedulers;

/**
 * publishOn: operador que afecta a los operadores siguientes
 * Schedulers: definicion
 */
@Slf4j
@SpringBootApplication
public class PublishOn implements CommandLineRunner {
    public static void main(String[] args) {
        SpringApplication.run(OnErrorMap.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        //publishOn();
    }

    public void publishOn(){
        Flux.range(1,2)
                .map(x -> {
                    log.info("Valor: {} | {}", x, Thread.currentThread().getName()); //hilo main
                    return x;
                })
                .publishOn(Schedulers.single()) //nuevo hilo no bloqueante
                .map(x -> {
                    log.info("Valor: {} | {}", x, Thread.currentThread().getName());
                    return x;
                })
                .publishOn(Schedulers.boundedElastic()) //nuevo hilo para procesos bloqueantes
                .map(x -> {
                    log.info("Valor: {} | {}", x, Thread.currentThread().getName());
                    return x;
                })
                .publishOn(Schedulers.immediate()) //reusa el hilo previo
                .map(x -> {
                    log.info("Valor: {} | {}", x, Thread.currentThread().getName());
                    return x;
                })
                .publishOn(Schedulers.newSingle("ffernacu")) //nuevo hilo con nombre personalizado
                .map(x -> {
                    log.info("Valor: {} | {}", x, Thread.currentThread().getName());
                    return x;
                })
                .subscribe();
    }
}
