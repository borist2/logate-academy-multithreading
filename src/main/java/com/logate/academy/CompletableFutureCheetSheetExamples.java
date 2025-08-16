package com.logate.academy;

import java.util.concurrent.CompletableFuture;

public class CompletableFutureCheetSheetExamples
{
    public static void main(String[] args)
    {
        CompletableFuture<Integer> base = CompletableFuture.supplyAsync(() ->
        {
            sleep(1000);
            return 40;
        });

        CompletableFuture<Integer> base2 = CompletableFuture.supplyAsync(() ->
        {
            sleep(2000);
            return 50;
        });

        // transform from T to U, but flattened
        CompletableFuture<String> a = base.thenApply(n -> "Answer: " + (n + 2)); // T -> U

        // consume the result of a, no return value
        CompletableFuture<Void> b = a.thenAccept(System.out::println);

        // Ignore the result of a, but run something else
        CompletableFuture<Void> c = a.thenRun(() -> System.out.println("done"));

        // Uses value and exception for something, but does not change a result. Useful for logging and similar
        CompletableFuture<String> d = a.whenComplete((n, e) -> System.out.println("Completed with " + n + " and exception " + e));

        // Handles exceptions, but returns a new result of the same type
        CompletableFuture<String> recovered = a.exceptionally(ex -> "fallback");

        // Handles exceptions, but returns a new result of a possible different type.
        CompletableFuture<Integer> normalized = a.handle((val, ex) -> ex == null ? 10 : 20);


        // Both to finish, produce a new result.
        CompletableFuture<Integer> both = base.thenCombine(base2, (p1, p2) -> p1 * p2);


        // Maps value to another future. T -> CompletableFuture<U>
        CompletableFuture<Void> done =
                CompletableFuture.supplyAsync(() -> 42)                 // async: get user id
                        .thenCompose(id ->                                   // use id to start another async task
                                CompletableFuture.supplyAsync(() -> "User-" + id))
                        .thenAccept(name -> System.out.println("Hello, " + name));


        // applyToEither — first to finish, transform its value -> new value
        slow("A", 200).applyToEither(slow("B", 100), first -> "first: " + first)
                .thenAccept(System.out::println).join();

        // acceptEither — first to finish, consume its value (side-effect)
        slow("A", 200).acceptEither(slow("B", 100),
                first -> System.out.println("first: " + first)).join();

        // runAfterEither — run when either finishes (ignores values)
        slow("A", 200).runAfterEither(slow("B", 100),
                () -> System.out.println("one finished")).join();

        // thenAcceptBoth — wait for both, consume both values
        slow("A", 150).thenAcceptBoth(slow("B", 120),
                (a1, b1) -> System.out.println(a1 + " & " + b1)).join();

        // runAfterBoth — wait for both, then run (ignores values)
        slow("A", 150).runAfterBoth(slow("B", 120),
                () -> System.out.println("both done")).join();

        // allOf — wait for all; collect results via join()
        var aa = slow("A", 120);
        var bb = slow("B", 80);
        var cc = slow("C", 160);
        CompletableFuture.allOf(aa, bb, cc)
                .thenRun(() -> System.out.println("all: " + a.join() + ", " + b.join() + ", " + c.join()))
                .join();

        // anyOf — first of many; result type is Object
        CompletableFuture.anyOf(slow("A", 120), slow("B", 80), slow("C", 200))
                .thenAccept(first -> System.out.println("anyOf first: " + first))
                .join();

    }

    static void sleep(long ms)
    {
        try
        {
            Thread.sleep(ms);
        } catch (InterruptedException e)
        {
            throw new RuntimeException(e);
        }
    }

    static CompletableFuture<String> slow(String name, long ms)
    {
        return CompletableFuture.supplyAsync(() ->
        {
            sleep(ms);
            return name;
        });
    }
}
