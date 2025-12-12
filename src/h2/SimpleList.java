package h2;

public class SimpleList {
	
	Node head;
	
	public SimpleList() {
		
		head = new Node(Integer.MIN_VALUE);
		head.next = null;
	}
	
	
	public Node getFirst() {
		return head.next;
	}
	
	public Node getLast() {
		Node last = head.next;
		if ( last == null ) {
			return null;
		}
		while (last.next != null ) {
			last = last.next;
			
		}
		return last;
		}
	
	
	public void append( int newValue ) {
		
		Node newNode = new Node( newValue );
		
		Node last = getLast();
		if ( last == null ) {
			head.next = newNode;
		} else {
			last.next = newNode;
		}
	}
	
	public Node findFirst( int value ) {
		Node a = head.next;
		while ( a != null) {
			if (a.value == value) {
				return a;
			}
			a = a.next;
			}
			return null;
		}
	
    public boolean insertAfter(int prevValue, int newValue) {
        Node b = findFirst(prevValue);
        if (b == null) {
        	return false;
        } else {
        Node c = new Node(newValue);
        c.next = b.next;
        b.next = c;
        return true;
        }
    }

    public boolean delete(int value) {
        if (value == Integer.MIN_VALUE) return false;

        Node d = head;
        Node e = head.next;

        while (e != null) {
            if (e.value == value) {
                d.next = e.next; 
                return true;
            }
            d = e;
            e = e.next;
        }
        return false;
    }
}
