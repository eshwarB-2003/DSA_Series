package LinkedList;

public class Main {
    static void main() {
        LinkedList ll = new LinkedList(1);
        System.out.println(ll.getHead());
        System.out.println(ll.getTail());
        System.out.println(ll.getLength());
        ll.printAll();
    }

}
