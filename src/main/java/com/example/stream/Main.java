package com.example.stream;

import java.util.Arrays;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

public class Main {

    public static void main(String[] args) {
        // TODO Auto-generated method stub

        // Why to use Stream API.

        /*
         * Less code – No need for manual loops. Chaining operations – Filter,
         * transform, and collect data in one flow. Parallel processing – Easy to run
         * tasks in parallel using .parallelStream(). Functional style – Works well with
         * lambdas and method references.
         */

        System.out.println("Sorted");
        System.out.println();
        List<Integer> rollNoList = Arrays.asList(20, 10, 1, 56, 48, 78, 28);
        // List<Integer> sortedList = rollNoList.stream().sorted().collect(Collectors.toList());
        List<Integer> sortedListRev = rollNoList.stream().sorted(Comparator.reverseOrder()).collect(Collectors.toList());
        sortedListRev.forEach(System.out::println);

        System.out.println("Top 2 by reverse sort");
        System.out.println();
        List<Integer> rollNoList1 = Arrays.asList(20, 10, 1, 56, 48, 78, 28);
        // List<Integer> sortedList = rollNoList.stream().sorted().collect(Collectors.toList());
        List<Integer> sortedListRev1 = rollNoList1.stream().sorted(Comparator.reverseOrder()).limit(2).collect(Collectors.toList());
        sortedListRev1.forEach(System.out::println);

        System.out.println();
        System.out.println("Filter");
        System.out.println();
        List<Integer> studentIdCardNo = Arrays.asList(20, 19, 1, 56, 48, 78, 28);
        List<Integer> studentIdCardNoFiltered = studentIdCardNo.stream().filter(num -> num % 2 == 0)
                .collect(Collectors.toList());
        studentIdCardNoFiltered.forEach(System.out::println);

        System.out.println();
        System.out.println("Map + Filter");
        System.out.println();
        List<String> studentName = Arrays.asList("Alice", "Bob", "Charlie", "Sophia", "Emma");
        List<String> studentNameMapped = studentName.stream().filter(name -> name.startsWith("S"))
                .map(String::toUpperCase).collect(Collectors.toList());
        studentNameMapped.forEach(System.out::println);

        System.out.println();
        System.out.println("Filter + Map + Sorted");
        System.out.println();
        List<Integer> studentRoomNo = Arrays.asList(21, 19, 1, 56, 48, 78, 28);
        List<Integer> studentRoomNoFinal = studentRoomNo.stream().filter(num -> num % 2 == 0).map(num -> num + 10)
                .sorted().collect(Collectors.toList());
        studentRoomNoFinal.forEach(roomNo -> {
            System.out.println(roomNo);
        });

        System.out.println();
        System.out.println("Find Max");
        System.out.println();
        List<Integer> rollNoBoysList = Arrays.asList(20, 10, 1, 56, 48, 78, 28);
        Integer rollNoBoysListMax = rollNoBoysList.stream().max((a, b) -> a.compareTo(b)).get();
        System.out.println(rollNoBoysListMax);

        System.out.println();
        System.out.println("Find Distinct - unique");
        System.out.println();
        List<Integer> rollNoGirlsList = Arrays.asList(20, 10, 1, 56, 48, 78, 28, 20);
        List<Integer> rollNoGirlsListUnique = rollNoGirlsList.stream().distinct().collect(Collectors.toList());
        rollNoGirlsListUnique.forEach(System.out::println);

        System.out.println();
        System.out.println("Sum");
        System.out.println();
        List<Integer> list45 = Arrays.asList(20, 10, 1, 56, 48, 78, 28, 20);
        Integer list45Sum = list45.stream().reduce(0, (a, b) -> a + b);
        System.out.println(list45Sum);

        System.out.println();
        System.out.println("Matches");
        System.out.println();
        List<Integer> list46 = Arrays.asList(20, 10, 1, 56, 48, 78, 28, 20);
        // noneMatch // anyMatch
        boolean isAllEven = list46.stream().allMatch(num -> num % 2 == 0);
        System.out.println("isAllEven - " + isAllEven);

        System.out.println();
        System.out.println("Find First");
        System.out.println();
        List<Integer> list47 = Arrays.asList(20, 10, 1, 56, 48, 78, 28, 20);
        Optional<Integer> firstNo = list47.stream().findFirst();
        System.out.println("firstNo - " + firstNo.get());

        System.out.println();
        System.out.println("Find Duplicates");
        System.out.println();
        List<Integer> list48 = Arrays.asList(20, 10, 1, 56, 48, 78, 28, 20, 10);
        Set<Integer> seen = new HashSet<>();
        Set<Integer> duplicates = list48.stream().filter(n -> !seen.add(n)).collect(Collectors.toSet());
        duplicates.forEach(System.out::println);

        // Parallel Stream used for heavy operations.

        System.out.println();
        System.out.println("Collect to Set");
        System.out.println();
        List<String> fruits = Arrays.asList("apple", "banana", "apple");
        Set<String> set = fruits.stream().collect(Collectors.toSet());
        set.forEach(System.out::println);

        System.out.println();
        System.out.println("Flat Map");
        System.out.println();
        List<List<String>> listFl = Arrays.asList(Arrays.asList("John", "Smith"), Arrays.asList("Michael", "Brown"));
        List<String> newList = listFl.stream().flatMap(List::stream).collect(Collectors.toList());
        newList.forEach(System.out::println);

    }

}
