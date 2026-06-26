// [6/26/2026 10:07 PM] 𝒪𝓂𝒶𝒾𝓇♧𝔗𝔥𝔞𝔫𝔦♧: Insert at Fisrt 
class Node { 
 int data; 
 Node next; 
 // We should create a Constructor 
 Node(int data) { 
 this.data = data; 
 this.next = null; 
 } 
} 
//If we want to use this example at java 
public class LinkedListExample { 
 static Node first = null; // head of the list 
 // Method to insert at beginning at list and give the Number 
 public static void insertAtBeginning(int data) { 
 Node newNode = new Node(data); 
 newNode.next = first; 
 first = newNode; 
 } 
 // Method to display the list for displaying at list we use this method 
 public static void display() { 
 Node temp = first; 
 while (temp != null) { 
 System.out.print(temp.data + " -> "); 
 temp = temp.next;
[6/26/2026 10:08 PM] 𝒪𝓂𝒶𝒾𝓇♧𝔗𝔥𝔞𝔫𝔦♧: } 
 System.out.println("null"); 
 } 
 public static void main(String[] args) { 
 insertAtBeginning(10); 
 insertAtBeginning(20); 
 insertAtBeginning(30); 
 display(); // it mean’s that we want to display or do the function that we create 
 } 
} 
// (Insert at END) 
When we want to insert at end of the node 
class Node { 
 int data; 
 Node next; 
 Node(int data) { 
 this.data = data; 
 this.next = null; 
 } 
} 
public class LinkedListExample {
static Node first = null; 
 // Insert at END 
 public static void insertAtEnd(int data) { 
 Node newNode = new Node(data); 
 // If list is empty 
 if (first == null) { 
 first = newNode; 
 return; 
 } 
 // Go to last node 
 Node temp = first; 
 while (temp.next != null) { 
 temp = temp.next; 
 } 
 // Attach new node at the end 
 temp.next = newNode; 
 } 
 // Display 
 public static void display() { 
 Node temp = first; 
 while (temp != null)} { 
 System.out.print(temp.data + " -> "); 
 temp = temp.next;}
public static void search(int key) { 
 Node temp = first; 
 while (temp != null) { 
 if (temp.data == key) { 
 System.out.println("Found: " + key); 
 return; 
 } 
 temp = temp.next; 
 } 
 System.out.println("Not Found"); 
}
// Delete at First 
class Node { 
 int data; 
 Node next; 
 Node(int data) { 
 this.data = data; 
 this.next = null; 
 } 
} 
public class DeleteFirst { 
 static Node first = null; 
 public static void insert(int data) { 
 Node newNode = new Node(data); 
 newNode.next = first; 
 first = newNode; 
 } 
 // Delete first node 
 public static void deleteFirst() { 
 if (first == null) { 
 System.out.println("List is empty"); 
 return; 
 }
 first = first.next; 
 } 
 public static void display() { 
 Node temp = first; 
 while (temp != null) { 
 System.out.print(temp.data + " -> "); 
 temp = temp.next; 
 } 
 System.out.println("null"); 
 } 
 public static void main(String[] args) { 
 insert(10); 
 insert(20); 
 insert(30); 
 deleteFirst(); 
 display(); 
 } 
}
 //Delete at End 
class Node { 
 int data; 
 Node next; 
 Node(int data) { 
 this.data = data; 
 this.next = null; 
 } 
} 
public class DeleteEnd { 
 static Node first = null; 
 public static void insert(int data) { 
 Node newNode = new Node(data); 
 newNode.next = first; 
 first = newNode; 
 } 
 // Delete last node 
 public static void deleteEnd() { 
 if (first == null) { 
 System.out.println("List is empty"); 
 return; 
 }
 // If only one node 
 if (first.next == null) { 
 first = null; 
 return; 
 } 
 Node temp = first; 
 while (temp.next.next != null) { 
 temp = temp.next; 
 } 
 temp.next = null; 
 } 
 public static void display() { 
 Node temp = first; 
 while (temp != null) { 
 System.out.print(temp.data + " -> "); 
 temp = temp.next; 
 } 
 System.out.println("null"); 
 } 
 public static void main(String[] args) { 
 insert(10); 
 insert(20); 
 insert(30);
 deleteEnd(); 
 display(); 
 } 
} 
//Delete by Key 
class Node { 
 int data; 
 Node next; 
 Node(int data) { 
 this.data = data; 
 this.next = null; 
 } 
} 
public class DeleteByKey { 
 static Node first = null; 
 public static void insert(int data) { 
 Node newNode = new Node(data); 
 newNode.next = first; 
 first = newNode;
[6/26/2026 10:10 PM] 𝒪𝓂𝒶𝒾𝓇♧𝔗𝔥𝔞𝔫𝔦♧: } 
 // Delete by key 
 public static void delete(int key) { 
 if (first == null) { 
 System.out.println("List is empty"); 
 return; 
 } 
 if (first.data == key) { 
 first = first.next; 
 return; 
 } 
 Node temp = first; 
 Node prev = null; 
 while (temp != null && temp.data != key) { 
 prev = temp; 
 temp = temp.next; 
 } 
 if (temp == null) { 
 System.out.println("Key not found"); 
 return; 
 } 
 prev.next = temp.next;
 } 
 public static void display() { 
 Node temp = first; 
 while (temp != null) { 
 System.out.print(temp.data + " -> "); 
 temp = temp.next; 
 } 
 System.out.println("null"); 
 } 
 public static void main(String[] args) { 
 insert(10); 
 insert(20); 
 insert(30); 
 delete(20); 
 display(); 
 } 
}