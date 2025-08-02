package assignments;

public class A18 {
    public void driver(){

    }

}
class Person5{
    private String name;
    private int age;
    public Person5(){
        this("ram",4);
    }
    public Person5(String name,int age){
        this.name=name;
        this.age=age;
    }
    public String getName(){
        return name;
    }
    public int getAge(){
        return age;
    }



}
class Employee3 extends Person5{
    private double salary;
    public Employee3(){
        this(5000);
    }
    public Employee3(double salary){
        this.salary=salary;
    }
    public void showEmployeeData(){
        System.out.println("name "+getName());
        System.out.println("Age "+getAge());
        System.out.println("name "+salary);

    }
}

class Circle4{
    private int radius;
    private static final double PI;
    {
        radius=5;
    }
    static {
        PI=3.14;
    }

    public void setRadius(int r){
        radius=r;
    }
    public int getRadius(){
        return radius;
    }
    public double getArea(){
        return PI*radius*radius;
    }


}



class A{
    private int a;
    public int getA(){
        return a;
    }
    public void f1(int a){

    }
}
class B extends A{
    private int a;
    public void f1(int a){
        this.a=a;
        System.out.println(super.getA());
    }

}














