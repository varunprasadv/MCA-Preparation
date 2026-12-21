import java.util.*;
public class RecentCounter933 {
    Queue<Integer> q = new ArrayDeque<>();
    public int ping(int t){
        q.add(t);
        while(q.peek() < t - 3000){
            q.remove();
        }
        return q.size();
    }
    public static void main(String[] args) {
        RecentCounter933 r = new RecentCounter933();
        System.out.println(r.ping(1));
        System.out.println(r.ping(1001));
        System.out.println(r.ping(3001));
        System.out.println(r.ping(3002));
    }
}
