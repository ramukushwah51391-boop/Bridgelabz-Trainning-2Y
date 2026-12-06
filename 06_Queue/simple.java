import java.util.*;

class stack {
    int top;
    int arr[];

    public stack(int size) {
        this.top = -1;
        arr = new int[size];
    }

   public void push(int x) {
        if (top == arr.length - 1) {
            System.out.println("Stack is full"+" ");
        } else {
            top++;
            arr[top] = x;
        }
    }

    public void display() {
        for (int i = top; i >= 0; i--) {
            System.out.print(arr[i] + " ");
        }
    }
    public void peek(){
        if(top==-1){
            System.out.println("Stack is empty");
            return;
        }
         System.out.println("top element "+ arr[top]);
    }
    public void pop(){
        if(top==-1){
            System.out.println("empty stack");
            return;
        }
        System.out.println("pop element "+ arr[top]);
        top--;
    }
}

public class simple {
    public static void main(String[] args) {

        stack st = new stack(5);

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