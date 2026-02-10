package org.example;

import java.util.*;
import java.util.function.*;
import java.util.stream.Collectors;

public class StudentDataProcessor {



    @FunctionalInterface
    interface StudentFormatter {
        String format(Student student);
    }



    static class Student {
        private String id;
        private String firstName;
        private String lastName;
        private String gender;
        private List<Integer> grades;

        public Student(String id, String firstName, String lastName, String gender, List<Integer> grades) {
            this.id = id;
            this.firstName = firstName;
            this.lastName = lastName;
            this.gender = gender;
            this.grades = grades;
        }

        public String getId() { return id; }
        public String getFirstName() { return firstName; }
        public String getLastName() { return lastName; }
        public String getGender() { return gender; }
        public List<Integer> getGrades() { return grades; }

        public double getAverage() {
            return grades.stream()
                    .mapToInt(Integer::intValue)
                    .average()
                    .orElse(0);
        }

        public String getFullName() {
            return firstName + " " + lastName;
        }

        @Override
        public String toString() {
            return getFullName() +
                    " (ID: " + id + ", Gender: " + gender +
                    ", Avg: " + String.format("%.2f", getAverage()) + ")";
        }
    }




    static List<Student> createSampleStudents() {
        return Arrays.asList(
                new Student("S001", "Ali", "Hayek", "M", List.of(95, 97, 96, 98, 95)),
                new Student("S002", "Sara", "Nassar", "F", List.of(75, 80, 65, 90, 70)),
                new Student("S003", "Ahmad", "Saleh", "M", List.of(55, 60, 50, 58, 62)),
                new Student("S004", "Lina", "Khalil", "F", List.of(40, 45, 35, 50, 42)),
                new Student("S005", "Omar", "Zaid", "M", List.of(66, 70, 72, 68, 65)),
                new Student("S006", "Noor", "Ayyad", "F", List.of(78, 74, 80, 76, 79))
        );
    }




    public static void main(String[] args) {



        Supplier<List<Student>> studentSupplier = StudentDataProcessor::createSampleStudents;
        List<Student> students = studentSupplier.get();



        StudentFormatter nameAndAvg =
                s -> s.getFullName() + " | Avg: " + String.format("%.2f", s.getAverage());

        StudentFormatter idAndName =
                s -> s.getId() + " - " + s.getFullName();

        StudentFormatter upperNameFormatter =
                s -> s.getFullName().toUpperCase();

        System.out.println("Formatted Students:");
        for (Student s : students) {
            System.out.println(nameAndAvg.format(s));
            System.out.println(idAndName.format(s));
            System.out.println(upperNameFormatter.format(s));
        }




        Predicate<Student> isPassing = s -> s.getAverage() >= 60;
        Function<Student, String> toLine = s -> String.format("%s (ID: %s) Avg: %.2f",
                s.getFullName(), s.getId(), s.getAverage());
        Consumer<String> printer = System.out::println;





        System.out.println("\n=== Stream API Examples ===");


        List<Student> passingStudents = students.stream()
                .filter(isPassing)
                .collect(Collectors.toList());

        printer.accept("Passing students (>= 60):");
        passingStudents.stream()
                .map(toLine)
                .forEach(printer);


        List<String> upperNames = students.stream()
                .map(Student::getFullName)
                .map(String::toUpperCase)
                .collect(Collectors.toList());
        printer.accept("\nUppercase names: " + upperNames);




        System.out.println("\n=== Partitioning (Pass/Fail) ===");
        Map<Boolean, List<Student>> passFail = students.stream()
                .collect(Collectors.partitioningBy(isPassing));

        printer.accept("PASS:");
        passFail.get(true).stream().map(toLine).forEach(printer);

        printer.accept("FAIL:");
        passFail.get(false).stream().map(toLine).forEach(printer);



        System.out.println("\n=== Grouping & Stats ===");


        Map<String, Long> countByGender = students.stream()
                .collect(Collectors.groupingBy(Student::getGender, Collectors.counting()));
        printer.accept("Count by gender: " + countByGender);

        // Average of averages by gender
        Map<String, Double> avgByGender = students.stream()
                .collect(Collectors.groupingBy(Student::getGender,
                        Collectors.averagingDouble(Student::getAverage)));
        printer.accept("Average (by gender): " + avgByGender);



        System.out.println("\n=== Top 3 Students ===");
        int topNumber = 3;

        List<Student> topStudents = students.stream()
                .sorted(Comparator.comparingDouble(Student::getAverage).reversed())
                .limit(topNumber)
                .collect(Collectors.toList());

        printer.accept("Top " + topNumber + ":");
        topStudents.stream().map(toLine).forEach(printer);


        // toMap (ID -> Student)

        System.out.println("\n=== Map (ID -> Student) ===");

        Map<String, Student> byId = students.stream()
                .collect(Collectors.toMap(Student::getId, Function.identity()));

        printer.accept("Lookup example (S003): " + byId.get("S003"));




        System.out.println("\n=== Collections Sorting ===");

        List<Student> sortedByAverage = new ArrayList<>(students);
        sortedByAverage.sort(Comparator.comparingDouble(Student::getAverage));

        printer.accept("Sorted by average (ASC):");
        sortedByAverage.stream().map(toLine).forEach(printer);
    }
}
