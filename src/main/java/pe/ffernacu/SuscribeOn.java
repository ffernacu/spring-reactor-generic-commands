package pe.ffernacu;

import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import reactor.core.publisher.Flux;
import reactor.core.scheduler.Schedulers;

/**
 * publishOn: operador que afecta a los operadores anteriores y siguientes
 * Schedulers: definicion del tipo de hilo
 */
@Slf4j
@SpringBootApplication
public class SuscribeOn implements CommandLineRunner {

    public void suscribeOn(){
        Flux.range(1,2)
                .map(x -> {
                    log.info("Valor: {} | {}", x, Thread.currentThread().getName()); //hilo main
                    return x;
                })
                .subscribeOn(Schedulers.single()) //nuevo hilo
                .map(x -> {
                    log.info("Valor: {} | {}", x, Thread.currentThread().getName());
                    return x;
                })
                .map(x -> {
                    log.info("Valor: {} | {}", x, Thread.currentThread().getName());
                    return x;
                })
                .map(x -> {
                    log.info("Valor: {} | {}", x, Thread.currentThread().getName());
                    return x;
                })
                .subscribe();
    }

    public void publishSuscribeOn(){
        Flux.range(1,2)
                .publishOn(Schedulers.single())
                .map(x -> {
                    log.info("Valor: {} | {}", x, Thread.currentThread().getName());
                    return x;
                })
                .publishOn(Schedulers.boundedElastic()) //mayor jerarquia
                .map(x -> {
                    log.info("Valor: {} | {}", x, Thread.currentThread().getName());
                    return x;
                })
                .subscribeOn(Schedulers.newSingle("ffernacu")) //menor jerarquia
                .map(x -> {
                    log.info("Valor: {} | {}", x, Thread.currentThread().getName());
                    return x;
                })
                .subscribe();
    }

    public void suscribeSuscribeOn(){
        Flux.range(1,2)
                .subscribeOn(Schedulers.single()) //,ayor jerarquia
                .map(x -> {
                    log.info("Valor: {} | {}", x, Thread.currentThread().getName());
                    return x;
                })
                .map(x -> {
                    log.info("Valor: {} | {}", x, Thread.currentThread().getName());
                    return x;
                })
                .subscribeOn(Schedulers.newSingle("ffernacu")) //menor jerarquia
                .map(x -> {
                    log.info("Valor: {} | {}", x, Thread.currentThread().getName());
                    return x;
                })
                .subscribe();
    }

    @Override
    public void run(String... args) throws Exception {
        //suscribeSuscribeOn();
    }

    public static void main(String[] args) {
        SpringApplication.run(OnErrorMap.class, args);
    }
}
