
class node {
    int data;
    node next;

    public node(int data) {
        this.data = data;
        this.next = null;
    }
}

public class bylinkedlist {

    node top;

    public bylinkedlist() {
        top = null;
    }

    void push(int data) {
        node newnode = new node(data);

        newnode.next = top;
        top = newnode;
    }
    void peek() {
        if (top == null) {
            System.out.println("Stack is empty");
        }
    System.out.println("top element "+top.data);
    }

    void pop() {
        if (top == null) {
            System.out.println("Stack is empty");
        } else {
            top = top.next;
        }
    }

    void display() {
        node temp = top;

        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
    }

    public static void main(String[] args) {

        bylinkedlist st = new bylinkedlist();

        st.push(10);
        st.push(20);
        st.push(30);
        st.push(40);
        st.push(50);

        st.display();
        System.out.println();
        st.peek();
        
        st.pop();
       
        st.display();
    }
}
