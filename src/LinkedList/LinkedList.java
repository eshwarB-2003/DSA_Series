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
        public Node getHead(){
            return head;
        }
        public Node getTail(){
            return tail;
        }
        public int getLength(){
            return length;
        }

        public void append(int value){
        Node newNode = new Node(value);
        if(length == 0 ){
            head = newNode;
            tail = newNode;
        }
        else {
            tail.next = newNode;
            tail = newNode;
        }
        length++;
        }

        public void prepend(int value){
        Node newNode = new Node(value);
        if(length == 0) {
            head = newNode;
            tail = newNode;
            length++;
        }
        else{
            newNode.next = head;
            head = newNode;
            length++;
        }
        }


        public Node RemoveLast(){
        Node temp = head;
        Node pre = head;
        if(length == 0){
            return null;
        }
        else {
            while(temp.next != null){
                pre = temp;
                temp = temp.next;
            }
            tail = pre;
            tail.next = null;
            length--;

        }
        return temp;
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
