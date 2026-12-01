import java.util.function.Consumer;
 class Student{
    String name;
    int age;
    Student(String name, int age){
        this.name=name;
        this.age=age;
    }
}
public class consumer {
    public static void main(String[] args) {
      Consumer<Student> display = (s) -> System.out.println("Name: " + s.name + ", Age: " + s.age);
           Consumer<Student> display1 = (s) -> System.out.println("Name: " + s.name + ", Age: " + s.age);
      Student student1 = new Student("Alice", 20);
      Student student2 = new Student("Bob", 25);
        display.accept(student1); // Name: Alice, Age: 20
        display1.accept(student2); // Name: Bob, Age: 25
    }
}
