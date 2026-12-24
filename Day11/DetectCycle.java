public class DetectCycle {
    static class Node{
        int data;
        Node next;

        Node(int data){
            this.data = data;
        }
    }    
    public static void main(String[] args) {
        Node a = new Node(10);
        Node b = new Node(20);
        Node c = new Node(30);
        a.next = b;
        b.next = c;
        c.next = b;

        Node slow = a, fast = a;

        while(fast != null && fast.next != null){
            slow = slow.next;
            fast = fast.next.next;
            if(slow==fast){
                System.out.println("Cycle found");
                return;
            }
        }
        System.out.println("No cycle");
    }
}
