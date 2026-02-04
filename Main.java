class Node{
    int data;
    Node next;
    Node(int ele){
        data = ele;
        next =  null;
    }
}
class LinkedList{
    Node head = null; //empty LinkedList
    void insertAtEnd(int ele){
        Node nn =  new Node(ele); //convert int to LinkedList
        // if LinkedList is empty
        if(head==null){
            head = nn;
            return;
        }
        // go to the last Node
        Node temp = head;
        while(temp.next!=null){
            temp = temp.next;
        }
        temp.next = nn;
    }
    void insertAtBegin(int ele){
        Node nn = new Node(ele); // create a node
        //if LinkedList is empty
        if(head==null)
        {
            head = nn;
            return;
        }
        nn.next = head; // building the connection
        head = nn; //make urself as head node.
    }
    void insertAtMiddle(){

    }
    void display(){
        Node temp = head;
        while(temp!=null){
            System.out.println(temp.data);
            temp = temp.next;
        }
    }
    void search(int ele){
        Node temp = head;
        while(temp!=null){
            if(temp.data==ele){
                System.out.println("element found");
                return;
            }
        }
    }
}
public class Main
{
	public static void main(String[] args) {
	    LinkedList ll = new LinkedList();
	    ll.insertAtEnd(1);
	    ll.insertAtEnd(2);
	    ll.insertAtEnd(3);
	    ll.insertAtBegin(4);
	    ll.insertAtBegin(5);
	    ll.insertAtEnd(10);
	    
	    // ll.display();
        ll.search(5);
	
	}
}


// HOW CREATE NODE


// class Node{
//     int data;
//     Node next;
//     Node(int ele){
//         data = ele;
//         next = null;
//     }
// }
// public class Main{
//     public static void main(String args[]){
//         Node n = new Node(5);
//     }
// }



// Class Code




// class Node{
//     int data;
//     Node next;
//     Node(int ele){
//         data = ele;
//         next = null;
//     }
// }

// class LinkedList{
//     Node head = null; // empty ll 
//     void insertAtEnd(int ele){
//         Node nn = new Node(ele);
//         // if LL is empty
//         if(head==null){
//             head = nn; 
//             return;
//         }
//         // go to the last Node
//         Node temp = head;
//         while(temp.next!=null){
//             temp = temp.next;
//         }
//         temp.next = nn; 
//     }
    
//     void insertAtBegin(int ele){
//         Node nn = new Node(ele); // create a node
//         // if LL IS empty
//         if(head==null){
//             head = nn;
//             return;
//         }
//         nn.next = head;// building the connection
//         head = nn; // make urself as head node.
//     }
    
//     void insertAtMiddle(int ele, int index){
        
//         Node nn = new Node(ele);
//         if(index>length()){
//             System.out.print("enter correct index");
//         }
        
//         Node temp = head;
//         for(int i=0;i<index-1;i++){
//             temp = temp.next;
//         }
//         nn.next = temp.next; // saving ur next add 
//         temp.next= nn; // build the connection 
//     }
    
//     int deleteAtFront(){
//         if(head==null){
//             return -1;
//         }
//         int del = head.data;
//         head = head.next;
//         return del;
//     }
    
//     int deleteAtLast(){
//         if(head==null){
//             return -1;
//         }
//         // go to last prev data 
//         Node temp = head;
//         while(temp.next!=null && temp.next.next!=null){
//             temp = temp.next;
//         }
//         // temp - last prev node 
//         int del = temp.next.data; // store the last node data
//         temp.next = null;
//         return del;
//     }
    
//     void deleteAtIndex(int index){
        
//         Node temp = head;
        
//         // move to the prev node 
//         for(int i=0;i<index-1;i++){
//             temp = temp.next;
//         }
//         temp.next = temp.next.next;
//     }
    
//     void display(){
//         Node temp= head;
//         while(temp!=null){
//             System.out.println(temp.data);
//             temp = temp.next;
//         }
//     }
//     int length(){
//         int c = 0;
//         Node temp= head;
//         while(temp!=null){
//             c++;
//             temp = temp.next;
//         }
//         return c;
//     }
//     void search(int ele) {
//     	Node temp= head;
//         while(temp!=null){
//             if(temp.data==ele) {
//             	System.out.println("element found");
//             	return;
//             }
//             temp = temp.next;
//         }
//         System.out.println("element not found");
//     }

// }
// public class Main
// {
// 	public static void main(String[] args) {
// 	    LinkedList ll = new LinkedList();
// 	    ll.insertAtEnd(1);
// 	    ll.insertAtEnd(2);
// 	    ll.insertAtEnd(3);
// 	    ll.insertAtBegin(4);
// 	    ll.insertAtBegin(5);
// 	    ll.insertAtEnd(10);
// 	    ll.insertAtMiddle(20,4);
// 	    ll.deleteAtLast();
// 	    ll.display(); // 5 4 1 2 3 10
// 	}
// }


// DOUBLY LINKEDLIST

class Node{
    int data;
    Node prev;
    Node next;
    Node(int ele){
    data = ele;
    next = null;
    prev = null;
    }
}

// add ele at last
// add ele at first

class DoublyLinkedList{
    Node head = null;
    void addAtLast(int ele){
        Node nn = new Node(ele);
        if(head==temp){
            head = nn;
            return;
        }
        Node temp = head;
        while(temp!=null){
            temp = temp.next;
        }
        temp.next = nn;
        nn.prev = temp;
    }
    void addAtFirst(){
        Node nn = new Node();
        if(head==null){
            head = nn;
            return;
        }
        nn.next = head;
         head = nn;
         head.prev =nn;
    }
    void deleteAtEnd(){
        if(head==null){
            System.out.println("Empty LL")
            return;
        }
        while()
    }


    // delete at end
    // delete at Front


}