package LinkedList;

public class Main {
    static void main() {
        LinkedList ll = new LinkedList(4);
        // ll.append(5);
        // ll.append(29);
        // ll.append(2);
           ll.prepend(1);
        System.out.println(ll.getHead());
        System.out.println(ll.getTail());
        System.out.println(ll.getLength());
      //  System.out.println(ll. RemoveLast().value);
        ll.printAll();
    }

}
