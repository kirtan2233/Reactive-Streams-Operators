import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import java.time.Duration;

public class Main {
    public static void main(String[] args) throws InterruptedException {

        System.out.println("====================================");
        System.out.println("💡 REACTIVE STREAMS OPERATORS DEMO 💡");
        System.out.println("====================================\n");

        // Example 1: map()
        System.out.println("🔹 Map Operator: Squares of numbers");
        Flux.range(1, 5)
                .map(i -> i * i)
                .doOnNext(i -> System.out.println("Result: " + i))
                .subscribe();
        System.out.println();

        // Example 2: filter()
        System.out.println("🔹 Filter Operator: Even numbers only");
        Flux.range(1, 10)
                .filter(i -> i % 2 == 0)
                .doOnNext(i -> System.out.println("Even: " + i))
                .subscribe();
        System.out.println();

        // Example 3: flatMap()
        System.out.println("🔹 FlatMap Operator: Expanding elements");
        Flux.just("A", "B")
                .flatMap(letter -> Flux.just(letter + "1", letter + "2"))
                .doOnNext(System.out::println)
                .subscribe();
        System.out.println();

        // Example 4: reduce()
        System.out.println("🔹 Reduce Operator: Summing numbers");
        Flux.range(1, 5)
                .reduce((a, b) -> a + b)
                .subscribe(sum -> System.out.println("Total Sum: " + sum));
        System.out.println();

        // Example 5: merge()
        System.out.println("🔹 Merge Operator: Combining two streams");
        Flux<String> stream1 = Flux.just("A", "B");
        Flux<String> stream2 = Flux.just("C", "D");
        Flux.merge(stream1, stream2).subscribe(System.out::println);
        System.out.println();

        // Example 6: zip()
        System.out.println("🔹 Zip Operator: Pairing names and ages");
        Flux<String> names = Flux.just("Kirtan", "Riya", "Aditya");
        Flux<Integer> ages = Flux.just(20, 21, 22);
        Flux.zip(names, ages, (n, a) -> n + " - " + a)
                .doOnNext(System.out::println)
                .subscribe();
        System.out.println();

        // Example 7: concat()
        System.out.println("🔹 Concat Operator: Sequentially joining streams");
        Flux.concat(Flux.just(1, 2), Flux.just(3, 4))
                .doOnNext(System.out::println)
                .subscribe();
        System.out.println();

        // Example 8: distinct()
        System.out.println("🔹 Distinct Operator: Removing duplicates");
        Flux.just(1, 2, 2, 3, 3, 4, 5, 5)
                .distinct()
                .doOnNext(i -> System.out.println("Unique: " + i))
                .subscribe();
        System.out.println();

        // Example 9: take()
        System.out.println("🔹 Take Operator: Taking first 3 elements");
        Flux.range(1, 10)
                .take(3)
                .doOnNext(i -> System.out.println("Taken: " + i))
                .subscribe();
        System.out.println();

        // Example 10: delayElements()
        System.out.println("🔹 DelayElements Operator: Asynchronous delay demonstration");
        Flux.just("One", "Two", "Three")
                .delayElements(Duration.ofMillis(400))
                .doOnNext(System.out::println)
                .blockLast(); // block to wait for all emissions

        System.out.println("\n✅ Reactive Stream Execution Complete!");
    }
}
