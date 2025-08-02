package OOPS;

public class Encapsulation {
    private String name;
    private int age;
    public void setName(String name){
        this.name = name;
    }
    public void setAge(int age) {
        this.age = age;
    }
    public String getName(){
        return name;
    }

    public int getAge() {
        return age;
    }

    public static void main(String[] args) {
        Encapsulation obj = new Encapsulation();
        obj.setName("Deb");
        obj.setAge(25);
        System.out.println(obj.getName() + " " + obj.getAge());
    }
}
