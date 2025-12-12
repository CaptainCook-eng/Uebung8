package h2;

public class H2_main {
	
	public static void main( String[] args ) {
		
	SimpleList myList = new SimpleList();
	myList.append(12);
	myList.append(45);
	myList.append(66);
	myList.append(12);
	myList.append(45);
	myList.append(60);
	myList.insertAfter(45, 4);
	System.out.println(myList.findFirst(45).next.value);
	myList.delete(45);
	Node a = myList.head;
	
	while( a.next != null ) {
		a = a.next;
		System.out.println( a.value );
		
	}
	
	}

}
