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
        if (tail == null){
            head = tail =newNode;
            return;
        }

        tail.next = newNode;
        tail = newNode;
    }

    public void add(int idx ,int data) {
        if (idx == 0){
            addFirst(data);
            return;
        }
        Node newNode = new Node(data);
        size++;
        Node temp = head;
        int i = 0;

        while (i<idx-1){
            temp = temp.next;
            i++;

        }

        //i = idx-1; temp -> prev
        newNode.next = temp.next;
        temp.next = newNode;
    }

    public int removeLast(){
        if (size == 0){
            System.out.println("ll is empty");
            return Integer.MIN_VALUE;
        }
        else if (size == 1){
            int value = head.data;
            head = tail = null;
            size = 0;
            return value;
        }
        Node prev = head;
        for (int i = 0;i<size-2;i++){
            prev = prev.next;
        }
      int value = prev.next.data;
      prev.next = null;
      tail = prev;
      size--;
      return value;
    }
    public int removeFirst(){
        if (size == 0){
            System.out.println("ll is empty");
            return Integer.MIN_VALUE;
        }
        else if (size == 1){
            head = tail = null;
            size = 0;
        }
        int value = head.data;
        head = head.next;
        size--;
        return value;
    }

    static int iterativeSearch(int key) {
        int  i = 0;
        Node temp = head;
        while (temp!=null){
            if (temp.data == key){
                return i;
            }

            temp = temp.next;
            i++;
        }
        return -1;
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

        ll.addFirst(2);
        ll.print();
        ll.addFirst(1);
        ll.print();
        ll.addLast(3);
        ll.print();
        ll.addLast(4);
        ll.add(0,8);
        ll.print();

        System.out.println(size);
        ll.removeFirst();
        ll.print();
        System.out.println(size);

        ll.removeLast();
        ll.print();
        System.out.println(size);

        System.out.println(ll.iterativeSearch(3));
        System.out.println(ll.iterativeSearch(9));

        
    }
}
