

public class circular{
    static class xyj{
        int []arr = new int[5];
        int size = 0;
        int f = -1;
        int r = -1;
        public void add(int val){
            if(size==arr.length){
                System.out.println("queue is full");
                return;
            }else if(size==0){
f=r=0;
arr[0] = val;
            }else if (r<arr.length-1) {
                arr[++r] = val;

            }else if(r==arr.length-1){
                
                r=0;
                arr[0] = val;
            }
            size++;
        }
        public int remove(){
            if(size==0){
                System.out.println("queue is empty");
                return -1;
            }else{
                int res = arr[f];
                if(f==arr.length-1)f=0;
                else f++;
                size--;
                return res;
            }
        }
        public int peek(){
             if(size==0){
                System.out.println("queue is empty");
                return -1;
            }else{
                return arr[f];
            }
        }
        public void dis(){
             if(size==0){
                System.out.println("queue is empty");
                return;
            }
            if(f<=r){
                for(int i=f;i<=r;i++){
                    System.out.print(arr[i] + " ");
                }
            }else{
for(int i=f;i<arr.length;i++){
    System.out.print(arr[i] + " ");
}
for(int i=0;i<=r;i++){
    System.out.print(arr[i]+ " ");
}
            }
System.out.println(" ");
        }
    }
    public static void main(String [] args){
xyj st = new xyj();
st.add(1);
st.add(2);
st.add(3);
st.add(4);
st.add(5);
// st.add(5);
st.dis();
st.remove();
st.dis();
System.out.println(st.peek());
st.add(6);
st.dis();


    }
}