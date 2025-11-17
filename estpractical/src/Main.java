//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

class Student{
    private String name;
    private int rollno;
    private int marks;
    public void setmarks(int m){
        this.marks=m;
    }
    public int getmarks(){
        return this.marks;
    }
    public void setname(String n){
        this.name=n;
    }
    public String getname(){
        return this.name;
    }
    public void setrollno(int r){
        this.rollno=r;
    }
    public int getrollno(){
        return this.rollno;
    }

}
public class Main {
    public static void main(String[] args) {
     Student s1=new Student();
     s1.setname("Div");
     s1.setrollno(2);
     s1.setmarks(99);
     System.out.println("name: "+s1.getname() + " rollno: "+s1.getrollno()+" marks: "+s1.getmarks());

    }
}