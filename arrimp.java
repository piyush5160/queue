

public class arrimp{
    public static class  queue{
        int r = -1;
        int f = -1;
        int size = 0;
        int[] arr = new int[5];
        public void add(int val){
            if(r==arr.length-1){
                System.out.println("queue is full!!");
                return;
            }
            if(f==-1){
                r=f=0;
                arr[r] = val;
            }
            else{
                arr[++r] = val;
            
            }
    size++;
        }
        public int remove(){
            if(size==0){
                System.out.println("queue is empty");
                return -1;
            }
            f++;
            size--;
            return arr[f-1];
        }
        public int peek(){
             if(size==0){
                System.out.println("queue is empty");
                return -1;
            }
            return arr[f];
        }
        public boolean isEmpty(){
if(size==0)return true;
else return false;
        }
        public void dis(){
            if(size==0){
                  System.out.println("queue is full!!");
            }else{
                for(int i=f;i<=r;i++){
System.out.print(arr[i] + " ");

                }  
               
          }
           System.out.println(" ");
        }
        
    }
    public static  void main(String[] args) {
        queue q = new queue();
        q.add(1);
        q.add(2);
        q.add(3);
        q.add(4);
        q.dis();
        q.remove();
        q.dis();
       System.out.println( q.peek());
       


    }
}