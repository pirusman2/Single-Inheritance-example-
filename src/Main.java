

// so this is single inheritance in which there is 1 parent class and 1 child class


class ParentClass {
    void display(){
        System.out.println("parent class");
    }
}

class ChildClass extends ParentClass{
    void show(){
        System.out.println("child class");
    }
}












public class Main {
    public static void main(String[] args) {
        ChildClass child1 = new ChildClass();
        child1.display();
    }
}
