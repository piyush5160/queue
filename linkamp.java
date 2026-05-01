

class linkamp{
    public static  class link{
        int val;
        link next;
         link(int val){
            this.val = val;
        }
    }
   public static class queue {

    int size = 0;
    link head = null;
    link tail = null;

    public void add(int v) {
        link tem = new link(v);

        if (size == 0) {
            head = tail = tem;
        } else {
            tail.next = tem;
            tail = tem;
        }
        size++;   // ✅ increase size when adding
    }

    public int remove() {
        if (head == null) {
            System.out.println("queue is empty");
            return -1;
        } else {
            int result = head.val;
            head = head.next;
            size--;   // ✅ decrease size here
            return result;
        }
    }
    public int peek(){
        if (head == null) {
            System.out.println("queue is empty");
            return -1;
        }else{
            int a = head.val;
            return a;
        }

    }
    public void dis(){
        link tem1 = head;
while(tem1 != null){
    System.out.print(tem1.val + " ");
    tem1 = tem1.next;
}
        System.out.println(" ");
    }
}
    public static void main(String[] args) {
       queue q = new queue();
       q.add(1);
       q.add(2);
       q.add(3);
       q.add(4);
       q.dis();
q.remove();
q.dis();
System.out.println(q.peek());
    }
}