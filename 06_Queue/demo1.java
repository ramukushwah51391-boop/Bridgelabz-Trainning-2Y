 import java.util.*;
import java.util.concurrent.ArrayBlockingQueue;
public class demo1 {
    public static void main(String[] args){
        int arr[] = new int[4];
      Queue<Integer> q= new ArrayBlockingQueue<>(4);
  	 q.add(50);
     q.add(40);
     q.add(30);
     q.add(20);
     q.offer(10);
       System.out.println(q);
}

 }