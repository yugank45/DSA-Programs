public class Tut_97_Linked_list {

    public static class Node {
        int data;
        Node next;

        public Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    public static Node head;
    public static Node tail;
    public static int size;

    // add at beginning
    public void addFirst(int data) {
        Node newNode = new Node(data);
        size++;

        if (head == null) {
            head = tail = newNode;
            return;
        }

        newNode.next = head;
        head = newNode;
    }

    static void addLast(int data) {
        Node newNode = new Node(data);
        size++;
        if (tail == null) {
            head = tail = newNode;
            return;
        }

        tail.next = newNode;
        tail = newNode;
    }

    public void add(int idx, int data) {
        if (idx == 0) {
            addFirst(data);
            return;
        }
        Node newNode = new Node(data);
        size++;
        Node temp = head;
        int i = 0;

        while (i < idx - 1) {
            temp = temp.next;
            i++;

        }

        //i = idx-1; temp -> prev
        newNode.next = temp.next;
        temp.next = newNode;
    }

    public int removeLast() {
        if (size == 0) {
            System.out.println("ll is empty");
            return Integer.MIN_VALUE;
        } else if (size == 1) {
            int value = head.data;
            head = tail = null;
            size = 0;
            return value;
        }
        Node prev = head;
        for (int i = 0; i < size - 2; i++) {
            prev = prev.next;
        }
        int value = prev.next.data;
        prev.next = null;
        tail = prev;
        size--;
        return value;
    }

    public int removeFirst() {
        if (size == 0) {
            System.out.println("ll is empty");
            return Integer.MIN_VALUE;
        }
        int value = head.data;
        if (size == 1) {
            head = tail = null;
            size = 0;
            return value;
        }

        head = head.next;
        size--;
        return value;
    }

    static int iterativeSearch(int key) {
        int i = 0;
        Node temp = head;
        while (temp != null) {
            if (temp.data == key) {
                return i;
            }

            temp = temp.next;
            i++;
        }
        return -1;
    }

    public int helper(Node head, int key) {
        if (head == null) {
            return -1;
        }
        if (head.data == key) {
            return 0;
        }
        int idx = helper(head.next, key);
        if (idx == -1) {
            return -1;
        }
        return idx + 1;

    }

    public int recSearch(int key) {
        return helper(head, key);

    }

    public void ReverseLinkedList() {
        Node prev = null;
        Node curr = tail = head;
        Node next;

        while (curr != null) {
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        head = prev;
    }

    //Company Question
    public void DeleteNthfromEnd(int n) {

        int sz = 0;
        Node temp = head;
        while (temp!=null){
            temp = temp.next;
            sz++;
        }

        if (n ==sz){
            head = head.next;
            return;
        }

        int i = 1;
        int iToFind = sz-n;
        Node prev = head;
        while (i < iToFind){
            prev = prev.next;
            i++;
        }

        prev.next = prev.next.next;
        return;



    }

    //Check If Number is Palindrome
    public Node findMid(Node head) {
        Node slow = head;
        Node fast = head;

        while (fast!= null && fast.next !=null){
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;//slow is my mid node

    }

    public boolean checkPalindrome() {
        //find mid
        if (head == null || head.next == null){
            return true;
        }

        Node midNode = findMid(head);

        //reverse 2nd half
        Node prev = null;
        Node curr = midNode;
        Node next;

        while (curr!=null){
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }

        Node right = prev;//right half head
        Node left = head;



        //check left half & right half
        while (right!=null){
            if (left.data != right.data){
                return false;
            }
            left = left.next;
            right = right.next;


        }
        return true;

    }

    public boolean isCycle() {
        Node slow = head;
        Node fast = head;

        while (fast!=null && fast.next!=null){
            slow = slow.next;
            fast = fast.next.next;
            if (slow == fast){
                return true;
            }

        }
        return false;

    }

    // print linked list
    public void print() {
        Node temp = head;

        if (head == null) {
            System.out.println("LL is empty");
            return;
        }

        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.println("null");
    }

    public static void main(String[] args) {
        Tut_97_Linked_list ll = new Tut_97_Linked_list();

//        ll.addFirst(2);
//
//        ll.addFirst(2);
//
//        ll.addLast(3);
//
//        ll.addLast(2);
//        ll.add(0,8);
        head = new Node(1);
        head.next = new Node(2);
        head.next.next = new Node(3);
        head.next.next.next = head;


        ll.print();

//        System.out.println(size);
//        ll.removeFirst();
//        ll.print();
//        System.out.println(size);

//        ll.removeLast();
//        ll.print();
//        System.out.println(size);


//        System.out.println(ll.iterativeSearch(3));
//        System.out.println(ll.iterativeSearch(9));

//        System.out.println(ll.recSearch(3));
//        System.out.println(ll.recSearch(9));


//        ll.ReverseLinkedList();
//        ll.print();
//        System.out.println(ll.checkPalindrome());
        System.out.println(ll.isCycle());

    }
}
