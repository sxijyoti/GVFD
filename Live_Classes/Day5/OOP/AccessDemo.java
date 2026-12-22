package OOP;
class Student{
    private static String name= "Alisha";
    public String getName(){
        return name;
    }
}

public class AccessDemo {
    public static void main(String[] args){
        Student s = new Student();
        System.out.println("Name of Student: "+ s.getName());
    }
}
