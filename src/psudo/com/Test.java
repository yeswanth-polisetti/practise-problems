package psudo.com;

class Student{
	static int a = 10;
    public Student(){
        System.out.println("Constructor is executing...");
    }
    public static void display(){
        System.out.println(a);
    }
    public static String sample(){
        return "sample menthod executing...";
    }
}
class Test extends Student{
    public static void main(String[] args) {
    	Student s1 = new Student();  // creating object
    	Student s2 = new Student();
    	Student s3 = new Student();
    }
}