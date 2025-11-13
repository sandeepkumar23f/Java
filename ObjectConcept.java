package basic;
class Calculator{
    public int add (int a,int b){
        System.out.println("we are in add");
        return a+b;
    }
}
public class ObjectConcept {
    public static void main(String[] args) {
        Calculator c = new Calculator();
        int result = c.add(1,2);

        System.out.println(result);
    }
}
