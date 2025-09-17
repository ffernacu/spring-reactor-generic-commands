package pe.ffernacu;

import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import reactor.core.publisher.Flux;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

@Slf4j
@SpringBootApplication
public class Filter implements CommandLineRunner {

    List<String> dishes = new ArrayList<>();

    private void filter(){
        Predicate<String> predicate = e -> e.startsWith("Pan");
        Flux.fromIterable(dishes)
                .filter(predicate)
                .subscribe(log::info);
    }

    @Override
    public void run(String... args) throws Exception {
        //setDishes();
        //filter();
    }

    public void setDishes(){
        dishes.add("Pan con chicharron");
        dishes.add("Tacos al pastor");
        dishes.add("Bandeja Paisa");
    }

    public static void main(String[] args) {
        SpringApplication.run(Filter.class, args);
    }

}