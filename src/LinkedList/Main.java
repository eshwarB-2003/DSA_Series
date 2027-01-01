package LinkedList;

public class Main {
    static void main() {
        LinkedList ll = new LinkedList(4);
       ll.append(5);
      ll.append(29);
       ll.append(2);
       ll.prepend(1);
       // System.out.println(ll.getHead().value);
       // System.out.println(ll.getTail().value);
       // System.out.println(ll.getLength());
      // System.out.println(ll. RemoveFirst().value);
       // System.out.println(ll.getValue(0).next);
      //  ll.insertNode(0, 5);
     //   System.out.println(ll.removeNode(0));
     //   System.out.println(ll.middleNode().value);
        ll.nthNodeFromEnd(9);
        ll.printAll();
       // ll.reverse();
       //
       // ll.printAll();
    }

}
