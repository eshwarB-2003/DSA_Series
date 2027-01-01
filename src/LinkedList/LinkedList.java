package LinkedList;


import java.util.NoSuchElementException;

public class LinkedList {
    private Node head;
    private Node tail;
    private int length;

    class Node {
        int value;
        Node next;

        Node(int value) {
            this.value = value;
        }
    }

    public LinkedList(int value) {
        Node newNode = new Node(value);
        head = newNode;
        tail = newNode;
        length = 1;
    }

    public Node getHead() {
        return head;
    }

    public Node getTail() {
        return tail;
    }

    public int getLength() {
        return length;
    }

    public void append(int value) {
        Node newNode = new Node(value);
        if (length == 0) {
            head = newNode;
            tail = newNode;
        } else {
            tail.next = newNode;
            tail = newNode;
        }
        length++;
    }

    public void prepend(int value) {
        Node newNode = new Node(value);
        if (length == 0) {
            head = newNode;
            tail = newNode;
            length++;
        } else {
            newNode.next = head;
            head = newNode;
            length++;
        }
    }


    public Node RemoveFirst() {
        if (length == 0) {
            return null;
        } else {
            Node temp = head;
            head = head.next;
            temp.next = null;
            length--;
            if (length == 0) {
                temp = null;
            }
            return temp;
        }
    }

    public Node RemoveLast() {
        Node temp = head;
        Node pre = head;
        if (length == 0) {
            return null;
        } else {
            while (temp.next != null) {
                pre = temp;
                temp = temp.next;
            }
            tail = pre;
            tail.next = null;
            length--;

        }
        return temp;
    }

    public Node removeNode(int index){
        if(index < 0 || index >= length){
            return null;
        }
        else if(index == 0){
            RemoveFirst();
        }
        else if(index == length){
            RemoveLast();
        }
            Node temp = getValue(index);
            Node prev = getValue(index-1); ;
            prev.next = temp.next;
            temp.next  = null;
            length--;
        return temp;
    }


    public Node getValue(int index) {
        int count = 0;
        if (index < 0 || index >= length) {
            return null;
        } else {
            Node temp = head;
            while (count < index) {
                temp = temp.next;
                count++;
            }
            return temp;
        }
    }

    public boolean insertNode(int index, int value) {
        if (index < 0 || index > length || value < 0) {
            return false;
        } else if (index == 0) {
            prepend(value);
            return true;
        } else if (index == length) {
            append(value);
            return true;
        }
        Node newNode = new Node(value);
        Node temp = getValue(index-1);
        newNode.next = temp.next;
        temp.next = newNode;
        length++;
        return true;
}

    public boolean setNode(int index, int value){
        Node temp = getValue(index);
        while(temp != null){
            temp.value = value;
            return true;
        }
      return false;
    }

    public void reverse(){

        if(length == 0){
            System.out.println("No values to reverse ll");
        }
        else {
            Node temp = head;
            head = tail;
            tail = temp;
            Node before = null;
            int count  = 0;
            while (count < length) {
                Node after = temp.next;
                temp.next = before;
                before = temp;
                temp = after;
                count++;
            }
            printAll();
        }
    }

    public Node middleNode(){

            Node fast = head;
            Node slow = head;

            while(fast != null && fast.next != null){
                slow = slow.next;
                fast = fast.next.next;
            }
        return slow;
    }

      public  void nthNodeFromEnd(int index){
        if(index <= 0 ){
            throw new IllegalArgumentException("Index must be greater than 0");
        }
        else if( head == null) {
            throw new IllegalArgumentException("Linked List is empty");
        }
        Node fast = head;
        Node slow = head;
        Node prev = null;
        int i = 0;
        while(i < index){
            if (fast == null) {
                throw new IllegalArgumentException(
                        "Index exceeds list length"
                );
            }
            fast = fast.next;
            i++;
        }
        if(fast == null) {
            head = head.next;
            length--;
            return;
        }


        while(fast != null){
            prev = slow;
            fast = fast.next;
            slow = slow.next;
        }
        prev.next = slow.next;
        length--;
      }




        public void printList(){
        Node temp = head;
        while(temp != null){
            System.out.println(temp.value);
            temp = temp.next;
        }
        }


        public void printAll(){
        if(length == 0){
            System.out.print("Head: Null");
            System.out.println("Tail: Null");
        }
        else{
            System.out.println("Head: " + head.value);
            System.out.println("Tail: " + tail.value);
        }
        System.out.println("Length: "+ length);
        System.out.println("LinkedList: ");
        if( length == 0){
            System.out.println("Empty");
        }
        else{
            printList();
        }
        }
    }
