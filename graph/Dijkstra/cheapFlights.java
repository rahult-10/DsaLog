// LC : 787. Cheapest Flights Within K Stops
// GFG : Shortest Path with at most k Nodes
class Solution {
    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
        List<int[]>[] adj = new ArrayList[n];
        for(int i = 0; i < n; i++){
            adj[i] = new ArrayList<>();
        }
        for(int[] f : flights){
            adj[f[0]].add(new int[]{f[1], f[2]});
        }

        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> (a[0] - b [0]));
        pq.offer(new int[]{0, src, 0});
        int[][] dist = new int[n][k+2];
        for(int[] row : dist){
            Arrays.fill(row, Integer.MAX_VALUE);
        }
        dist[src][0] = 0;

        while (!pq.isEmpty()) {

            int[] curr = pq.poll();
            int cost = curr[0];
            int city = curr[1];
            int flightsTaken = curr[2];

            if (city == dst) {
                return cost;
            }

            if (flightsTaken == k + 1) {
                continue;
            }

            for (int[] next : adj[city]) {
                int nextCity = next[0];
                int price = next[1];
                int newCost = cost + price;
                int newFlights = flightsTaken + 1;

                if (newCost < dist[nextCity][newFlights]) {
                    dist[nextCity][newFlights] = newCost;
                    pq.offer(new int[]{newCost, nextCity, newFlights});
                }
            }
        }

        return -1;
    }
}