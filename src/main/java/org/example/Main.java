package org.example;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Main {
    public static void main(String[] args) {
//Stream Generation 1
        PropUtils utils = new PropUtils();
        utils.generate(5)
                .forEach(System.out::println);

//Flatening  2
        List<List<Prop>> nestedList = List.of(
                List.of(
                        new Prop(UUID.randomUUID(), "A", 1),
                        new Prop(UUID.randomUUID(), "B", 2)
                ),
                List.of(
                        new Prop(UUID.randomUUID(), "C", 3)
                )
        );
        utils.toIds(nestedList).forEach(System.out::println);

// Counts 3
        Stream<Integer> stream = Stream.of(1, 81, 3, 4, 5, 6, 7, 56);
        long count = utils.countEvenNumbers(stream);
        System.out.println(count);

//Shortening Operations  4
        var string = "   NikaOOO Nika, how are you?";
        Stream<Character> original = string.chars().mapToObj(c -> (char) c);
        var result = utils.getFirstWordFromOriginalStream(original)
                .map(String::valueOf)
                .collect(Collectors.joining());
        System.out.println(result);

//Indirect Mapping  5
        List<Prop> props = List.of(
                new Prop(UUID.randomUUID(), "Alice", 42),
                new Prop(null, null, 7)
        );

        utils.extractNonNullProperties(props.stream()).forEach(System.out::println);

//Sorting  6
        List<Prop> input = List.of(
                new Prop(UUID.randomUUID(), "banana", 3),
                new Prop(UUID.randomUUID(), "apple", 1),
                new Prop(UUID.randomUUID(), "carrot", 1),
                new Prop(UUID.randomUUID(), "apple", 2),
                new Prop(UUID.randomUUID(), null, 2)
        );
        utils.sortByValueAndThenByName(input.stream()).forEach(System.out::println);

 // Filter by Property   7

        Stream<Prop> props1 = Stream.of(
                new Prop(UUID.randomUUID(), "Alice", 10),
                new Prop(UUID.randomUUID(), null, 20),
                new Prop(UUID.randomUUID(), "Bob", 30)
        );

        utils.getNotNullNames(props1).forEach(System.out::println);
//Stateful filter

        UUID id1 = UUID.randomUUID();
           Stream<Prop> props2 = Stream.of(
                new Prop(id1, "Alice", 10),
                new Prop(id1, null, 20),
                new Prop(id1, "Bob", 30)
        );
        utils.deleteDuplicateObjectsById(props2).forEach(System.out::println);

//Aggregation

        Stream<Prop> props3 = Stream.of(
                new Prop(UUID.randomUUID(), "Alice", 10),
                new Prop(UUID.randomUUID(), null, 20),
                new Prop(UUID.randomUUID(), "Bob", 30)
        );
        System.out.println(utils.getNameOfTheHighestValue(props3));

//Combining Collectors

        List<Prop> props4 = List.of(
                new Prop(UUID.fromString("00000000-0000-0000-0000-000000000001"), "Report", 1),
                new Prop(UUID.fromString("00000000-0000-0000-0000-000000000002"), "Report", 2),
                new Prop(UUID.fromString("00000000-0000-0000-0000-000000000003"), "Audit", 3),
                new Prop(UUID.fromString("00000000-0000-0000-0000-000000000004"), "Audit", 3)
        );

        utils.findConflictingNames(props4.stream()).forEach(System.out::println);


//Stateful Collectors

        List<Prop> props5 = List.of(
                new Prop(UUID.randomUUID(), "apple", 10),
                new Prop(UUID.randomUUID(), "apple", 20),
                new Prop(UUID.randomUUID(), "banana", 15));
        System.out.println(utils.getSumValuesForName(props5.stream()));
 //Collector Chaining
        Stream<Integer> numbers = Stream.of(1, 2, 3, 4, 5, 6);
        System.out.println(utils.getSumOfOddEndEvenNumbers(numbers));

//Custom Aggregation
        List<Prop> props6 = List.of(
                new Prop(UUID.randomUUID(), "Alice", 5),
                new Prop(UUID.randomUUID(), "Bob", 10),
                new Prop(UUID.randomUUID(), "Charlie", 3)
        );
        System.out.println(utils.getNameOfHighestAndLowestValue(props6.stream()));
}}