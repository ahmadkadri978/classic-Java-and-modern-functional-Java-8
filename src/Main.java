import classes.Person;

import java.util.*;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {

        List<Person> people = Arrays.asList(
                new Person("Ali", 25, "Aleppo"),
                new Person("Ahmad", 30, "Damascus"),
                new Person("Ramzi", 31, "Aleppo"),
                new Person("Fahd", 55, "Damascus")
        );

        // Part 1: Filter people older than 25 and get their names
        List<String> oldPeople = people.stream()
                .filter(person -> person.getAge() > 25)
                .map(person -> person.getName())
                .collect(Collectors.toList());
        System.out.println("people older than 25 and get their names:");
        oldPeople.forEach(person -> System.out.println(person));

        // Part 2: Get a list of unique cities
        Set<String> uniqueCities = people.stream()
                .map(Person::getCity)
                .collect(Collectors.toSet());
        System.out.println("a list of unique cities:");
        uniqueCities.forEach(System.out::println);

        // Part 3: Count how many people live in each city (old way)
        Map<String, Integer> cityCount = new HashMap<>();

        for (Person p : people) {
            String city = p.getCity();
            if (cityCount.containsKey(city)) {
                cityCount.put(city, cityCount.get(city) + 1);
            } else {
                cityCount.put(city, 1);
            }
        }
        System.out.println("Count how many people live in each city (old way):");
        for (Map.Entry<String, Integer> entry : cityCount.entrySet()) {
            System.out.println(entry.getKey() + " --> " + entry.getValue());
        }
        // Part 3: Count how many people live in each city (stream way)
        Map<String, Long> countCity = people.stream()
                .collect(Collectors.groupingBy(
                        person -> person.getCity(),
                        Collectors.counting()
                ));
        System.out.println("Count how many people live in each city (stream way):");
        countCity.forEach((city, count) ->
                System.out.println(city + " --> " + count));


        // Part 4: Get the oldest person
        Optional<Person> oldest = people.stream()
                .max(Comparator.comparing(person -> person.getAge()));
        System.out.println("the oldest person is:");

        oldest.ifPresent(person->System.out.println(person));

        // Part 4:
        Map<String , List<String>> names = people.stream()
                .collect(Collectors.groupingBy(
                        Person::getCity,
                        Collectors.mapping(person -> person.getName(),
                                Collectors.toList())
                ));
        System.out.println("names of people who live in each city:");
        names.forEach((city,name)->
                System.out.println(city + " --> " + name));

        // Part 4 (old way)
        Map<String,List<String>> cityPeopleNames = new HashMap<>();
        for (Person p : people)
        {
            String city = p.getCity();
            String name = p.getName();

            if(!cityPeopleNames.containsKey(city))
            {
                cityPeopleNames.put(city,new ArrayList<>());
            }
            cityPeopleNames.get(city).add(name);
        }
        for(Map.Entry<String, List<String>> entry : cityPeopleNames.entrySet()){
            System.out.println(entry.getKey() + " --> " + entry.getValue());
        }



    }



}