
import java.util.*;
public class reverce{
    public static void main(String[] args){
        Queue<Integer> q = new LinkedList<>();
        q.add(1);
        q.add(2);
        q.add(3);
        q.add(4);
        int n = 2;
        System.out.println(q);
        Queue<Integer> qt = new LinkedList<>();
        Stack<Integer> st = new Stack<>();
        for(int i=0;i<2;i++){
            st.push(q.remove());
        }
        while(q.size()>0){
            qt.add(q.remove());
        }
        for(int i=0;i<2;i++){
            q.add(st.pop());
        }
        while(qt.size()>0){
            q.add(qt.remove());
        }
        // while(q.size()>0){
        //     st.push(q.remove());
        // }
        // while(st.size()>0){
        //     q.add(st.pop());
        // }
         System.out.println(q);
    }
}