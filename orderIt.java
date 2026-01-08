import java.util.*; 

public class orderIt {
    private static int findMoves(List<Integer> order) {
        int n = order.size();
        StringBuilder srcBuil = new StringBuilder();
        StringBuilder tarBuil = new StringBuilder();
        for (int val : order) 
            srcBuil.append((char) val);
        for (int i=0;i<n;i++) 
            tarBuil.append((char) i);

        String s = srcBuil.toString();
        String g = tarBuil.toString();
        if (s.equals(g))
            return 0;

        List<int[]> moves = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j <= n; j++) {
                int len = j - i;
                for (int k = 0; k <= n - len; k++) {
                    if (k == i) 
                        continue;
                    moves.add(new int[]{i, j, k});
                }
            }
        }

        
        Deque<String> fq = new ArrayDeque<>();
        Deque<String> bq = new ArrayDeque<>();
        Map<String, Integer> df = new HashMap<>();
        Map<String, Integer> db = new HashMap<>();

        fq.add(s);
        bq.add(g);
        df.put(s, 0);
        db.put(g, 0);

        while (!fq.isEmpty() && !bq.isEmpty()) {
            int ans;
            if (fq.size() <= bq.size()) {
                ans = expandLayer(fq, df, db, moves);
            } else {
                ans = expandLayer(bq, db, df, moves);
            }
            if (ans != -1) return ans;
        }

        return 0;
    }

    private static int expandLayer(Deque<String> q, Map<String, Integer> ds,
                                   Map<String, Integer> dist, List<int[]> moves) {
        int c = q.size();
        while (c-- > 0) {
            String curr = q.poll();
            int currDist = ds.get(curr);

            for (int[] m : moves) {
                int i = m[0], j = m[1], k = m[2];
                int len = j - i;

                String p = curr.substring(i, j);
                String r = curr.substring(0, i) + curr.substring(j);
                String n = r.substring(0, k) + p + r.substring(k);

                if (ds.containsKey(n)) continue;

                int newDist = currDist + 1;
                if (dist.containsKey(n)) {
                    return newDist + dist.get(n);
                }

                ds.put(n, newDist);
                q.add(n);
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) return;
        int n = sc.nextInt();
        sc.nextLine(); 
        sc.nextLine(); 

        List<String> shuffle = new ArrayList<>();
        List<String> ord = new ArrayList<>();

        for (int i = 0; i < n; i++) 
            shuffle.add(sc.nextLine());
        sc.nextLine(); 
        for (int i = 0; i < n; i++) 
            ord.add(sc.nextLine());

        Map<String, Integer> map = new HashMap<>();
        for (int i = 0; i < n; i++) 
            map.put(ord.get(i), i);

        List<Integer> seq = new ArrayList<>();
        for (String s : shuffle) 
            seq.add(map.get(s));

        System.out.print(findMoves(seq));
    }
}
