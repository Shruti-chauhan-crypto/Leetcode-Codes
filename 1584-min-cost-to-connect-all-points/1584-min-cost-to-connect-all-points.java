class Solution {
    public int minCostConnectPoints(int[][] points) {
        
        PriorityQueue<Pair> pq = new PriorityQueue<>((a,b) -> Integer.compare(a.cost,b.cost));
        HashSet<String> vis = new HashSet<>();
        int x1 = points[0][0];
        int y1 = points[0][1];
        pq.add(new Pair(x1,y1,0));
        int cost = 0;

        while(!pq.isEmpty()){
            Pair rv = pq.poll();

            if(vis.contains(rv.x + "," + rv.y)) continue;
            vis.add(rv.x + "," + rv.y);
            cost += rv.cost;

            for(int[] point : points){
                x1 = point[0];
                y1 = point[1];

                if(!vis.contains(x1 + "," + y1)) {
                    int dist = Math.abs(x1-rv.x) + Math.abs(y1-rv.y);
                    pq.add(new Pair(x1,y1,dist));
                }
            }
        }

        return cost;
    }
}

class Pair {
    int x;
    int y;
    int cost;

    Pair(int x, int y, int cost){
        this.x = x;
        this.y = y;
        this.cost = cost;
    }
}