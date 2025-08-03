package org.example;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class PropUtils {
    public Stream<Prop> generate(int n) {
        return IntStream.range(0, n).mapToObj(i -> new Prop(UUID.randomUUID(), "Prop" + i, i));
    }

    public Stream<UUID> toIds(List<List<Prop>> input) {
        return input.stream().flatMap(List::stream).map(Prop::id);
    }

    public long countEvenNumbers(Stream<Integer> numbers) {
        return numbers
                .filter(n -> n % 2 == 0)
                .count();
    }

    public Stream<Character> getFirstWordFromOriginalStream(Stream<Character> original) {
        return original.dropWhile(Character::isWhitespace)
                .takeWhile(c -> !Character.isWhitespace(c));
    }

    public Stream<String> extractNonNullProperties(Stream<Prop> props) {
        return props.flatMap(prop ->
                Stream.of(
                        prop.id() != null ? prop.id().toString() : null,
                        prop.name() != null ? prop.name() : null,
                        String.valueOf(prop.value())
                ).filter(Objects::nonNull)
        );
    }

    public List<Prop> sortByValueAndThenByName(Stream<Prop> input) {
        return input
                .sorted(Comparator
                        .comparingInt(Prop::value)
                        .thenComparing(Prop::name, Comparator.nullsLast(String::compareTo))
                )
                .toList();
    }

    public List<Prop> getNotNullNames(Stream<Prop> input) {
        return input.filter(prop -> prop.name() != null)
                .collect(Collectors.toList());
    }

    public List<Prop> deleteDuplicateObjectsById(Stream<Prop> input) {
        Set<UUID> seenIds = new HashSet<>();
        return input.filter(prop -> seenIds.add(prop.id()))
                .collect(Collectors.toList());
    }

    public String getNameOfTheHighestValue(Stream<Prop> input) {
        return input.max(Comparator.comparingInt(Prop::value))
                .map(Prop::name)
                .orElse(null);
    }

    public List<String> findConflictingNames(Stream<Prop> props) {
        return props.collect(Collectors.groupingBy(
                        Prop::name,
                        Collectors.mapping(Prop::id, Collectors.toSet())
                ))
                .entrySet().stream()
                .filter(entry -> entry.getValue().size() > 1)
                .map(Map.Entry::getKey)
                .collect(Collectors.toList());
    }

    public Map<String, Integer> getSumValuesForName(Stream<Prop> input) {
        return input.collect(
                Collectors.groupingBy(
                        Prop::name,
                        Collectors.summingInt(Prop::value)
                ));
    }

    public Map<String, Integer> getSumOfOddEndEvenNumbers(Stream<Integer> input) {
        return input.collect(Collectors.groupingBy(
                n -> n % 2 == 0 ? "even" : "odd",
                Collectors.summingInt(Integer::intValue)
        ));
    }

    public Map<String, String> getNameOfHighestAndLowestValue(Stream<Prop> input) {
        Comparator<Prop> comparingValues = Comparator.comparingInt(Prop::value);
        var list = input.toList();
        var minProp = list.stream().min(comparingValues);
        var maxProp = list.stream().max(comparingValues);

        Map<String, String> result = new HashMap<>();
        minProp.ifPresent(prop -> result.put("min", prop.name()));
        maxProp.ifPresent(prop -> result.put("max", prop.name()));
        return result;
    }
}

