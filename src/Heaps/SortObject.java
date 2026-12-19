package Heaps;
import java.util.Arrays;
class Student implements Comparable<Student>{
    String name;
    int marks;
    double cgpa;

    public Student(String name, int marks, double cgpa) {
        this.name = name;
        this.marks = marks;
        this.cgpa = cgpa;
    }
    public int compareTo(Student s){
        return Integer.compare(this.marks,s.marks);
    }
}
public class SortObject {
    static void main(String[] args) {
        Student s1 = new Student("Pawan yadav",203,7.8);
        Student s2 = new Student("Raju yadav",204,7.68);
        Student s3 = new Student("Roshni yadav",244,7.88);
        Student s4 = new Student("Vivek yadav",234,7.458);
        Student s5 = new Student("Ashish yadav",267,7.75);
        Student[] arr = {s1,s2,s3,s4,s5};
        Arrays.sort(arr);
        for(Student ele : arr){
            System.out.println(ele.name + " " + ele.marks +" "+ele.cgpa);
        }
    }
}
