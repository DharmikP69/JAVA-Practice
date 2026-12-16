import java.util.*;

class Student implements Comparable<Student> {
    private final String name;
    private final int marks;

    Student(String name, int marks) {
        this.name = name;
        this.marks = marks;
    }

    String getName() { return name; }
    int getMarks() { return marks; }

    @Override
    public int compareTo(Student o) {               // natural order: marks, ascending
        return Integer.compare(this.marks, o.marks);
    }

    @Override
    public String toString() {
        return name + ":" + marks;
    }
}

class ByName implements Comparator<Student> {       // Comparator is the interface here
    @Override
    public int compare(Student a, Student b) {
        return a.getName().compareTo(b.getName());
    }
}

class ByMarksDesc implements Comparator<Student> {
    @Override
    public int compare(Student a, Student b) {
        return Integer.compare(b.getMarks(), a.getMarks());
    }
}

class Roster {
    private final Comparator<Student> order;        // Roster HAS-A Comparator

    Roster(Comparator<Student> order) {             // the ordering comes in from outside
        this.order = order;
    }

    List<Student> sorted() {
        List<Student> list = new ArrayList<>(List.of(
            new Student("Ravi", 70), new Student("Asha", 90),
            new Student("Meena", 70), new Student("Kiran", 55)));
        list.sort(order);
        return list;
    }
}

public class J0163 {
    public static void main(String[] args) {
        Roster r1 = new Roster(new ByName());
        Roster r2 = new Roster(new ByMarksDesc());
        System.out.println(r1.sorted());                          // P1  [Asha:90, Kiran:55, Meena:70, Ravi:70]
        System.out.println(r2.sorted());                          // P2  [Asha:90, Ravi:70, Meena:70, Kiran:55]  Rvi was first in insertion that's why 
        System.out.println(new Roster(null).sorted());            // P3  (null order, what happens?)

        Comparator<Student> byName = new ByName();
        Roster r3 = new Roster(byName);
        Roster r4 = new Roster(byName);
        System.out.println(r3.sorted().equals(r4.sorted()));      // P4 true
        System.out.println(byName instanceof ByMarksDesc);        // P5 false

        TreeSet<Student> t = new TreeSet<>(new ByMarksDesc());
        t.addAll(r1.sorted());
        System.out.println(t.size());                             // P6  (what happened to one student?)

        // Roster r5 = new Roster();                              // P7  (compile time or run time?)
        // TreeSet<ByName> t2 = new TreeSet<>(); t2.add(new ByName());   // P8  (compile time or run time? which error?)
        // Collections.sort(new ArrayList<ByName>());             // P9  (compile time or run time?)
        // (un-comment P7, P8, P9 one at a time, never together)

        // P10 (one line, own words): when do you write Comparable, and when Comparator?
        // P11 (one line, own words): what does Roster gain by getting its Comparator through the constructor?
    }
}