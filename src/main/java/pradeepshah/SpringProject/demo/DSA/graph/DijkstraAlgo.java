package pradeepshah.SpringProject.demo.DSA.graph;


import java.util.*;

/**
 * time complexity: O((v + e)logV)
 * space complexity: O(V)
 */

class DijkstraAlgo {

    static List<List<List<Integer>>> constructAdj(int[][] edges, int V){
        List<List<List<Integer>>> adj = new ArrayList<>();

        for(int i=0;i<V;i++){
            adj.add(new ArrayList<>());
        }
        for(int i = 0; i<edges.length;i++){
            int u = edges[i][0];
            int v = edges[i][1];
            int wt = edges[i][2];
            List<Integer> e1 = new ArrayList<>();
            e1.add(v);
            e1.add(wt);
            adj.get(u).add(e1);
            List<Integer> e2 = new ArrayList<>();
            e2.add(u);
            e2.add(wt);
            adj.get(v).add(e2);
        }
        return adj;
    }

    static int[] dikshtra(int[][] edges, int V, int src){

        List<List<List<Integer>>> adj = constructAdj(edges,V);
        int[] dis = new int[V];
        Arrays.fill(dis, Integer.MAX_VALUE);
        dis[src] = 0;
        PriorityQueue<List<Integer>> pq = new PriorityQueue<>(Comparator.comparingInt(a -> a.get(0)));
        List<Integer> node = new ArrayList<>();
        node.add(dis[src]);
        node.add(src);
        pq.offer(node);
        while(!pq.isEmpty()){
            List<Integer> currNode = pq.poll();
            int currDis = currNode.get(0);
            int currSrc = currNode.get(1);
            // skip if duplicate entry, remove old, distance is already modified
            if(currDis  > dis[currSrc]) continue;
            // traverse the Nbr
            for(List<Integer> nbr : adj.get(currSrc)){
                int nbrNode = nbr.get(0);
                int nbrDis = nbr.get(1);

                if((nbrDis + currDis) < dis[nbrNode]){
                    dis[nbrNode] = nbrDis + currDis;
                    List<Integer> newNode = new ArrayList<>();
                    newNode.add(dis[nbrNode]);
                    newNode.add(nbrNode);
                    pq.offer(newNode);
                }
            }
        }
        return dis;
    }

    public static void main(String[] args) {
        int[][] edges = {
                {0, 1, 4}, {0, 2, 8}, {1, 4, 6},
                {2, 3, 2}, {3, 4, 10}
        };
        int V = 5;
        int src = 0;
        int[] result = dikshtra(edges, V, src);
        for(int d : result){
            System.out.println(d + " ");
        }
    }
}