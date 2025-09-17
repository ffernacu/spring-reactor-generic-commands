package pe.ffernacu;

import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.ArrayList;
import java.util.List;

/**
 * zipWith: procesa elementos de par en par de un flujo de datos
 */
@Slf4j
@SpringBootApplication
public class ZipWith implements CommandLineRunner {

    List<String> dishes = new ArrayList<>();
    List<String> clients = new ArrayList<>();

    /**
     * se procesa todos los elemento de par en par
     */
    public void ZipWith(){
        Flux<String> fx1 =  Flux.fromIterable(dishes);
        Flux<String> fx2 =  Flux.fromIterable(clients);
        fx1.
                zipWith(fx2, (d, c) -> c + " - " + d)
                .subscribe(log::info);
    }

    /**
     * solo procesa los valores existentes deacuerdo al indice de los datos
     */
    public void ZipWith2(){
        clients = new ArrayList<>();
        clients.add("Client 1");
        clients.add("Client 2");
        Flux<String> fx1 =  Flux.fromIterable(dishes);
        Flux<String> fx2 =  Flux.fromIterable(clients);
        fx1.
                zipWith(fx2, (d, c) -> c + " - " + d)
                .subscribe(log::info);
    }

    /**
     * se procesa todos los elemento de fomr a independiente
     */
    public void Merge(){
        Flux<String> fx1 =  Flux.fromIterable(dishes);
        Flux<String> fx2 =  Flux.fromIterable(clients);
        var fx3 = Flux.merge(fx1, fx2).subscribe(log::info);
    }

    public void Merge2(){
        Flux<String> fx1 =  Flux.fromIterable(dishes);
        Flux<String> fx2 =  Flux.fromIterable(clients);
        Mono<String> m1 = Mono.just("Mitocode");
        var fx3 = Flux.merge(fx1, fx2, m1).subscribe(log::info);
    }

    @Override
    public void run(String... args) throws Exception {
        //setDishes();
        //setClients();
        // ZipWith2();
    }

    public void setDishes(){
        dishes.add("Pan el con chicharron");
        dishes.add("Tacos al pastor");
        dishes.add("Bandeja Paisa");
    }
    public void setClients(){
        clients.add("Client 1");
        clients.add("Client 2");
        clients.add("Client 3");
    }

    public static void main(String[] args) {
        SpringApplication.run(ZipWith.class, args);
    }

}