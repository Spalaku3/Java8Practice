package com.shiva.practice.Streams;

import java.lang.reflect.Array;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class PracticeStreams1 {
    public static void main(String[] args) {
      //  System.out.println("Hi Shiva");
        // 1. List -> Stream
//        List<String> list = Arrays.asList("a", "b", "c");
//        System.out.println("Initial List printed" + list);
//        Stream<String> s = list.stream();
//        System.out.println("Stream List printed" + list);

        // 2. Array -> Stream
//        String [] a = new  String[]{"a", "b", "c"};
//        System.out.println("Initial Array printed" + Arrays.toString(a));


        // 3.Given a sentence find the word that has the highest length

//        String s = " I am learning Streams API in Java";
//
//        String ans = Arrays.stream(s.split(" "))
//                .min(Comparator.comparing(String::length)).get();
//
//        System.out.println(ans);

        // 4.Remove duplicates from the string and return in the same order

        //String s = "dabcadefg";

       // s.chars().distinct().mapToObj(x ->(char)x).forEach(System.out::println);

//        Stream<Character> stream = Stream.of('a', 'b', 'c');
//      //  stream.forEach(System.out::println);
//        IntStream ints = stream.mapToInt(ch -> ch);
//        System.out.println(Arrays.toString(ints.toArray()));

        // 5. Find the second highest length word in a sentence

       // String s = "I am learning Streams API in Java";

//        String t = Arrays.stream(s.split(" ")).
//        sorted(Comparator.comparing(String::length).reversed()).
//                skip(1).findFirst().get();

        // 6. Find the 2nd highest length word in a sentence

//        String s = "I am learning Streams API in Java";
//
//        Arrays.stream(s.split(" ")).sorted(Comparator.comparing(String::length)).forEach(x -> System.out.println(x+ " -> "+ x.length()));
//
//        Map<String, Integer> i = Arrays.stream(s.split(" ")).
//        sorted(Comparator.comparing(String::length).reversed())
//                .collect(Collectors.toMap(
//                        word -> word,
//                        String::length,
//                        (oldValue, newValue) -> oldValue,
//                        LinkedHashMap::new
//                ));
//
//        i.forEach((key, value) -> System.out.println(key + " -> " + value));

        // Given a sentence, find the occurrence of each word
//
//        String s = "I am learning Streams API in Java Java";
//
//        Map<String, Long> mp = Arrays.stream(s.split(" ")).collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
//
//        System.out.println(mp);


//        String s = "I am learning Streams API in Java";
//        Arrays.stream(s.split(" ")).filter(x -> x.replaceAll("[^aeiouAEIOU]", "").length()==2).forEach(System.out::println);

//        int [] arr = {1,2,3,4,5};
//
//        Arrays.stream(arr).mapToObj(String::valueOf).sorted(Collections.reverseOrder()).forEach(System.out::print);

//        int [] arr = {1,6,7,8,1,1,8,8,7};
//
//        int count =Arrays.stream(arr).distinct().sum();
//        System.out.println(count);
//     String s = "Hello World";
//     String ans =Arrays.stream(s.split("")).filter( c -> s.indexOf(c) == s.lastIndexOf(c)).findFirst().get();
//        System.out.println(ans);

        //String s = "Hello World";

//        String ans =Arrays.stream(s.split("")).filter(c -> s.indexOf(c) != s.lastIndexOf(c)).findFirst().get();
//        System.out.println(ans);

//        Map<Character, Long> ans = s.chars().mapToObj(c -> (char) c).collect(Collectors.groupingBy(Function.identity(),LinkedHashMap::new, Collectors.counting()));
//
//        char val = ans.entrySet().stream().filter(e -> e.getValue() > 1).map(Map.Entry::getKey).findFirst().get();
//        System.out.println(val);

//        int [] arr = {2,3,10, 14, 20, 24, 30, 34, 40, 44, 50, 54};
//        List<Integer> lo = Arrays.stream(arr).boxed().collect(Collectors.toList());
//        Map<Integer, List<Integer>> l =lo.stream().sorted().collect(Collectors.groupingBy((x -> x/10 * 10), LinkedHashMap::new,Collectors.toList()));
//        System.out.println(l);

//        String [] s = {"abc", "123", "456", "xyz"};
//
//        List<String> ls =Arrays.stream(s).toList();
//        List<Integer> l =ls.stream().filter(c -> c.matches("\\d+")).map(Integer::valueOf).collect(Collectors.toList());
//        System.out.println(l);

//        int [] arr= {12,5,6,9,2,4};
//        int h =Arrays.stream(arr).limit(2).reduce((a,b)->a*b).orElse(0);
//        System.out.println(h);

//        String[] s = {"pat","tap","pan","nap","Team","tree","meat"};
//        List<String> list = Arrays.asList(s);
//        Collection<List<String>> ll = list.stream()
//                .collect(Collectors.
//                groupingBy( c -> Arrays
//                        .stream(c.toLowerCase().split(""))
//                        .sorted()
//                        .collect(Collectors.toList()))).values();
//        System.out.println(ll);

//        int [] arr = {4,5,1,7,2,9};
//        IntStream.range(0,arr.length/2).map(x -> arr[x]*arr[arr.length-x-1]).forEach(System.out::println);

//        int [] arr = {5,0,1,0,8,0};
//        List<Integer> ls =Arrays.stream(arr).boxed().collect(Collectors.toList());
//
//        List<Integer> l1 =ls.stream().filter(c -> c == 0).collect(Collectors.toList());
//        List<Integer> l2 =ls.stream().filter(c -> c != 0).collect(Collectors.toList());
//        List<Integer> l3 = new ArrayList<>();
//        l3.addAll(l1);
//        l3.addAll(l2);
//        System.out.println(l3);

       // Map<Boolean,List<Integer>> l =ls.stream().collect(Collectors.partitioningBy(x->x!=0));
       // Collection<List<Integer>> lk =l.values();
//        List<Integer> lk = ls.stream().collect(Collectors.partitioningBy(x->x!=0)).values().stream().flatMap(v->v.stream()).collect(Collectors.toList());
//        System.out.println(lk);

//        List<Integer> nums = List.of(1, 2, 3, 4, 5);
//        List<Integer> k = nums.stream().collect(Collectors.partitioningBy(x -> x % 2 == 0)).values()
//                .stream().flatMap(c -> c.stream()).collect(Collectors.toList());
//        System.out.println(k);

     //   int [] arr = {5,4,3,2,1,0};
        //Arrays.stream(arr).distinct();
//        Map<Integer, List<Integer>> map =
//                Arrays.stream(arr)
//                        .boxed()
//                        .collect(Collectors.groupingBy(x -> x % 2));
//        System.out.println(map);

//        Map<Integer, Long> freq =
//                Arrays.stream(arr)
//                        .boxed()
//                        .collect(Collectors.groupingBy(
//                                x -> x,
//                                Collectors.counting()
//                        ));
//        System.out.println(freq);

//        List<Integer> kl = Arrays.stream(arr).boxed().collect(Collectors.toList());
//        Map<Integer, Long> kk =kl.stream().collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
//        System.out.println(kk);
//        boolean j = kk.values().stream().noneMatch(c -> c > 1);
//        System.out.println(j);

//        String [] str = { "ewe","jji","kwk","aha"};
//        List<String> jj = Arrays.stream(str).collect(Collectors.toList());
//        System.out.println(jj);
//        Map<String, List<String>> ll= jj.stream().collect(Collectors.groupingBy(c -> c.substring(1,2)));
//        System.out.println(ll);

        //<Integer> k = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        //int sum =k.stream().reduce(0, (x, y) -> x + y);
        //int sum =k.stream().mapToInt(Integer::valueOf).sum();

        //System.out.println(sum);

//        List<String> str = Arrays.asList("Zudio", "Puma", "Addidas","MAC","H&M");
//
//        List<String> lp= str.stream().sorted().collect(Collectors.toList());
//        System.out.println(lp);

//        List<Integer> l =Arrays.asList(1, 2, 3, 4, 5);
//        List<Integer>kl =l.stream().map(v -> v * v).collect(Collectors.toList());
//        System.out.println(kl);

//        List<Integer> list = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
//        List<Integer> jk =list.stream().filter(x -> x % 2 != 0).collect(Collectors.toList());
//        System.out.println(jk);

//        List<Integer> l1= Arrays.asList(1,2,3,4,5);
//        List<Integer> l2= Arrays.asList(6,7,8,9,10);
//
//        List<Integer> l3 = new ArrayList<>();
//        l3.addAll(l1);
//        l3.addAll(l2);
//        System.out.println(l3);

//        List<Integer> list1 = Arrays.asList(7,1,6,2,1,3,4,5);
//        int k = 3;
//
//        int n =list1.stream().sorted().skip(k-1).findFirst().get();
//        System.out.println(n);

//        List<String> list = Arrays.asList("123", "abc", "123abc", "45");
//
//        List<String> llk = list.stream().filter(c -> c.matches("\\d")).collect(Collectors.toList());
//        System.out.println(llk);

       // List<Integer> list1 =  Arrays.asList(1,2,3,4,5);
//        double d =list.stream().mapToDouble(Double::valueOf).average().orElse(0);
//        System.out.println(d);

//        List<Integer> list2 = Arrays.asList(3,5,6,7);
//
//        List<Integer> list3 = list1.stream().filter(list2::contains).collect(Collectors.toList());
//
//        System.out.println(list3);

//       Employee e1 = new Employee("Shiva","shiva.palakurthi@walmart.com");
//       Employee e2 = new Employee("Raja", "raja.pk@biztek.com");
//       Employee e3 = new Employee("Maneesh","Maneesh.kotha@walmart.com");
//
//       List<Employee> employees = Arrays.asList(e1,e2,e3);
//
//       Map<String, Long> l= employees.stream().map(x -> x.getEmail().substring(x.getEmail().indexOf("@"))).collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
//
//        System.out.println(l);

//        int a = 0;
//        int b= 1;
//        System.out.print(a+" ");
//        for(int i =0 ;i < 10; i++){
//            System.out.print(b+" ");
//            int sum = a +b;
//            a = b;
//            b = sum;
//        }
//
//        System.out.println();
//        List<Integer> list = Stream.iterate(new int []{0,1}, f -> new int[]{f[1],f[0]+f[1]}).limit(11).map(x -> x[0]).collect(Collectors.toList());
//        System.out.println(list);
//        Person p1 = new Person("Shiva","shiva.palakurthi@gmail.com",27);
//        Person p2 = new Person("Raja","raja.palakurthi@gmail.com",23);
//        Person p3 = new Person("Maneesh","maneesh.kotha@gmail.com",25);
//
//        List<Person> people = Arrays.asList(p1,p2,p3);
//        System.out.println(people);
//        String ld = people.stream().map(Person::getName).map(String::toUpperCase).collect(Collectors.joining(" | "));
//        System.out.println(ld);
//        Collector<Person,StringJoiner, String> pp = Collector.of(
//                () -> new StringJoiner((" | ")),
//                (j,p) -> j.add(p.name.toString().toUpperCase()),
//                (j1,j2)-> j1.merge(j2),
//                StringJoiner::toString);
//        System.out.println(pp);
//        String names = people.stream().collect(pp);
//        System.out.println(names);

        



    }
}
