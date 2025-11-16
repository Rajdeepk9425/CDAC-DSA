package com.example.datastructure;

public class QueueUsingArray {
	
	static int arr[];
	static int size;
	static int rear=-1;
	
	public QueueUsingArray(int n) {
		arr=new int[n];
		this.size=n;
	}
	
	public static boolean isEmpty() {
		return rear ==-1;
	}
	
	//enqueue-->ADD data
	public static void add(int data) {
		
		if(rear == size-1) {
			System.out.println("Queue is full");
			return;
		}
		
		rear++;
		arr[rear] = data;
	}
	
	//dequeue--> Remove data
	public static int remove() {
		
		if(isEmpty()) {
			System.out.println("Queue is Full");
			return -1;
		}
		
		int front = arr[0];
		for(int i=0; i<rear; i++) {
			arr[i] = arr[i+1];
		}
		rear--;
		return front;
	}
	
	public static int peek() {
		
		if(isEmpty()) {
			System.out.println("Queue is full");
			return -1;
		}
		
		int front = arr[0];
		return front;
	}
	
	
	public static void main(String[] args) {
		QueueUsingArray q = new QueueUsingArray(5);
		
		q.add(10);
		q.add(20);
		q.add(30);
		q.add(40);
		
		while(!q.isEmpty()) {
			System.out.println("values for the Queue array---" + q.peek());
			q.remove();
		}
	}

}
