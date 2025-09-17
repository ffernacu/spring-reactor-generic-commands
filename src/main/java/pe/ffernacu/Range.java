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
public class Range implements CommandLineRunner {

    List<String> dishes = new ArrayList<>();


    /**
     * range: crea un flujo de datos y recibe 2 parametros, el primero el valor de inicio y el segundo la cantidad de valores del rango
     */
    public void m4Range(){
        Flux<Integer> fx = Flux.range(0, 10);
        fx.map(x -> x * 2)
                .subscribe(s -> log.info("Data:{}", s));
    }

    /**
     * delayElements: genera hilos para ejecutar varios procesos a la vez mediante un tiempo de espera recibido por parametro
     * sleep: mantiene el hilo en espera para este caso el main, hasta que se cumpla el tiempo recibido por parametro
     */
    public void m5DelayRange() throws InterruptedException {
        Flux.range(10, 20)
                .delayElements(Duration.ofSeconds(1))
                .doOnNext(x->log.info("Data:{}", x))
                .subscribe();

        Thread.sleep(22000);
    }

    @Override
    public void run(String... args) throws Exception {
        //m5DelayRange();
    }

    public void setDishes(){
        dishes.add("Pan el con chicharron");
        dishes.add("Tacos al pastor");
        dishes.add("Bandeja Paisa");
    }

    public static void main(String[] args) {
        SpringApplication.run(Range.class, args);
    }

}