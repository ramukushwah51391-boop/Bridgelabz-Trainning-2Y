public class QueueImp {
    int arr[] = new int[5];
    int front;
    int rear;
    int size;
    public void queue(int data){
        arr[rear]=data;
        rear++;
        size++;
    }
     
    public void dis(){
         for(int i=front; i<rear; i++){
            System.out.print(arr[i]+" ");
        
    }
    }
    public static void main(String[] args){
        QueueImp q = new QueueImp();

        q.queue(10);
        q.queue(20);
        q.queue(30);
        q.queue(40);
        q.queue(50);

        q.dis();


    }

}

