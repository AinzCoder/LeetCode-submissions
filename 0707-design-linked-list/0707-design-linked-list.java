// class ListNode{
//     int val;
//     ListNode next;

//     public ListNode(int val){
//         this.val = val;
//         this.next = null;
//     }
// }
// class MyLinkedList {
//     private ListNode head;
//     private ListNode tail;
//     private int size;

//     public MyLinkedList() {
//         head = new ListNode(-1);
//         tail = head;
//         size = 0;
//     }
    
//     public int get(int index) {
//         if(index < 0 || index >= size) return -1;
    
//         ListNode cur = head.next;
//         for(int i=0;i<index;i++){
//             cur = cur.next;
//         }
//         return cur.val;
//     }
    
//     public void addAtHead(int val) {
//         ListNode newNode = new ListNode(val);
//         newNode.next = head.next;
//         head.next = newNode;

//         if(size == 0){
//             tail = newNode;
//         }
//         size++;
//     }
    
//     public void addAtTail(int val) {
//         tail.next = new ListNode(val);
//         tail = tail.next;
//         size++;
//     }
    
//     public void addAtIndex(int index, int val) {
//         if(index < 0 || index > size){
//             return;
//         }

//         if(index == 0){
//            addAtHead(val);
//             return;
//         }
//         if(index == size){
//             addAtTail(val);
//             return;
//         }
        
//         ListNode cur = head;
//         for(int i=0;i<index;i++){
//             cur = cur.next;
//         }

//         ListNode newNode = new ListNode(val);
//         newNode.next = cur.next;
//         cur.next = newNode;
//         size++;
//     }
    
//     public void deleteAtIndex(int index) {
//         int i=0;
//         ListNode cur = head;
//         while(cur!=null && i < index){
//             i++;
//             cur=cur.next;
//         }

//         if(cur != null && cur.next != null){
//             if(cur.next == tail){
//                 tail = cur;
//             }
//             cur.next = cur.next.next;
//             size--;
//         }
//     }
// }

class Node{
    int val;
    Node prev;
    Node next;
    public Node(int val){
        this.val = val;
        this.prev = null;
        this.next = null;
    }
}
public class MyLinkedList{
    private Node head;
    private Node tail;

    public MyLinkedList(){
        head = new Node(-1);
        tail = new Node(-1);
        head.next = tail;
        tail.prev = head;
    }

    public int get(int index){
        Node cur = head.next;
        while(cur!=null && index > 0){
            cur=cur.next;
            index--;
        }
        if(cur!=null && cur!=tail && index == 0){
            return cur.val;
        }
        return -1;
    }

    public void addAtHead(int val){
        Node newNode = new Node(val);
        newNode.prev = head;
        newNode.next = head.next;

        head.next.prev = newNode;
        head.next = newNode;
    }

    public void addAtTail(int val){
        Node newNode = new Node(val);
        newNode.next = tail;
        newNode.prev = tail.prev;

        tail.prev.next = newNode;
        tail.prev = newNode;
    }

    public void addAtIndex(int index, int val){
        Node cur = head.next;
        while(cur!= null && index > 0){
            cur = cur.next;
            index--;
        }
        if(cur!=null && index == 0){
            Node newNode = new Node(val);
            Node prev = cur.prev;
            Node next = cur;
            prev.next = newNode;
            next.prev = newNode;
            newNode.next = next;
            newNode.prev = prev;
        }
    }

    public void deleteAtIndex(int index){
        Node cur = head.next;
        while(cur!= null && index > 0){
            cur = cur.next;
            index--;
        }
        if(cur!=null && cur!=tail && index == 0){
            Node prev = cur.prev;
            Node next = cur.next;
            prev.next = next;
            next.prev = prev;
        }
    }
}
/**
 * Your MyLinkedList object will be instantiated and called as such:
 * MyLinkedList obj = new MyLinkedList();
 * int param_1 = obj.get(index);
 * obj.addAtHead(val);
 * obj.addAtTail(val);
 * obj.addAtIndex(index,val);
 * obj.deleteAtIndex(index);
 */