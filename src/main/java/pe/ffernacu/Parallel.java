package pe.ffernacu;

import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import reactor.core.publisher.Flux;
import reactor.core.scheduler.Schedulers;

/**
 * Parallel: operador que ejecuta hilo multiples de tipo new single
 */
@Slf4j
@SpringBootApplication
public class Parallel implements CommandLineRunner {

    public void parallel(){
        Flux.range(1,16)
                .parallel(8) //cantidad de nucleos del procesador
                .runOn(Schedulers.parallel())
                .map(x -> {
                    log.info("Valor: {} | Hilo: {}", x, Thread.currentThread().getName());
                    return x;
                })
                .subscribe();
    }

    @Override
    public void run(String... args) throws Exception {
        parallel();
    }

    public static void main(String[] args) {
        SpringApplication.run(OnErrorMap.class, args);
    }
}
