import java.util.*;
public class half{

    public static void main(String[] args) {
        Stack<Integer> s = new Stack<>();
        Queue<Integer> q = new LinkedList<>();
        q.add(1);
        q.add(2);
        q.add(3);
        q.add(4);
        q.add(5);
        q.add(6);
        q.add(7);
        q.add(8);
        System.out.println(q);
for(int i=0;i<q.size()/2;i++){
    s.push(q.remove());

}
while(s.size()>0){
    q.add(s.pop());
}
for(int i=0;i<q.size()/2;i++){
    s.push(q.remove());

}
while(s.size()>0){
    q.add(s.pop());
q.add(q.remove());
}
System.out.print(q);

    }
}