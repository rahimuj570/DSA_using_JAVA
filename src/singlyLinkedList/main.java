package singlyLinkedList;

import java.util.Scanner;

public class main {

	public static void main(String[] args) {

		Node head = null;
		Node mover = null;

		head = insertion(head);

//		After Insertion
		System.out.println("After Insertion");
		viewer(head);
		
		System.out.println("After insertion at first");
		head = insertAtFirst(head);
//		After insertion at first
		viewer(head);
		

		System.out.println("After insertion at last");
		head = insertAtLast(head);
//		After insertion at last
		viewer(head);

	}

	static Node insertion(Node head) {
		Node mover = null;
		while (true) {
			Scanner sc = new Scanner(System.in);
			int input = sc.nextInt();

			if (input == 0) {
				break;
			}

			Node newNode = new Node(input, null);

			if (head == null) {
				head = newNode;
				mover = head;
			} else {
				mover.next = newNode;
				mover = newNode;
			}
		}
		return head;
	}

	static void viewer(Node head) {
		Node mover = head;
		while (mover != null) {
			System.out.println(mover.value);
			mover = mover.next;
		}
	}

	static Node insertAtLast(Node head) {
		Scanner sc = new Scanner(System.in);
		int input = sc.nextInt();
		Node newNode = new Node(input, null);
		
		Node mover = head;
		while(mover!=null) {
			if(mover.next==null) {				
				mover.next=newNode;
				break;
			}
			mover = mover.next;
		}
		return head;
	}
	
	
	static Node insertAtFirst(Node head) {
		Scanner sc = new Scanner(System.in);
		int input = sc.nextInt();
		Node newNode = new Node(input, head);
		return newNode;
	}

}

class Node {
	int value;
	Node next;

	public Node(int value, Node next) {
		this.value = value;
		this.next = next;
	}

}