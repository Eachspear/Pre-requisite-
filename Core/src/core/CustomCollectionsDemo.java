package core;

import java.util.*;

//Custom class
class Students {
 int id;
 String name;

 Students(int id, String name) {
     this.id = id;
     this.name = name;
 }

 @Override
 public boolean equals(Object obj) {
     if (this == obj) return true;
     if (!(obj instanceof Students)) return false;
     Students s = (Students) obj;
     return this.id == s.id;
 }

 @Override
 public int hashCode() {
     return id;
 }

 @Override
 public String toString() {
     return id + " " + name;
 }
}
class NameComparator implements Comparator<Students> {
    @Override
    public int compare(Students s1, Students s2) {
        return s1.name.compareTo(s2.name);
    }
}
public class CustomCollectionsDemo {

 public static void main(String[] args) {

     // -------- LIST WITH CUSTOM OBJECT --------
     System.out.println("---- LIST DEMO ----");
     List<Students> list = new ArrayList<>();
     list.add(new Students(1, "Amit"));
     list.add(new Students(2, "Ravi"));
     list.add(new Students(1, "Amit")); // duplicate allowed

     
     Collections.sort(list, new NameComparator());

     for (Students s : list) {
         System.out.println(s);
     }

     System.out.println("\n---- SET DEMO ----");
     Set<Students> set = new HashSet<>();
     set.add(new Students(1, "Amit"));
     set.add(new Students(2, "Ravi"));
     set.add(new Students(1, "Amit")); // duplicate ignored

     for (Students s : set) {
         System.out.println(s);
     }

     System.out.println("\n---- MAP DEMO ----");
     Map<Integer, Students> map = new HashMap<>();
     map.put(1, new Students(1, "Amit"));
     map.put(2, new Students(2, "Ravi"));
     map.put(1, new Students(1, "Rahul")); // value replaced

     for (Map.Entry<Integer, Students> entry : map.entrySet()) {
         System.out.println(entry.getKey() + " : " + entry.getValue());
     }
 }
}
