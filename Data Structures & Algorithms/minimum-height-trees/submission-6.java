class Solution {
    public List<Integer> findMinHeightTrees(int n, int[][] edges) {
        if(n==1) return  Arrays.asList(0);
        Map<Integer,List<Integer>> mp = new HashMap<>();
        for(int i=0;i<n;i++){
            mp.put(i,new ArrayList<>());
        }
        for(int edge[]:edges){
            mp.get(edge[0]).add(edge[1]);
            mp.get(edge[1]).add(edge[0]);
        }
        List<Integer> leaves = new ArrayList<>();
        for(int i=0;i<n;i++){
            if(mp.get(i).size()==1){
                leaves.add(i);
            }
        }
        while(n>2){
            n=n-leaves.size();
            List<Integer> newLeaves = new ArrayList<>();
            for(Integer leave:leaves) {
                Integer next = mp.get(leave).get(0);
                mp.get(next).remove(leave);
                if(mp.get(next).size()==1){
                    newLeaves.add(next);
                }
            }
            leaves=newLeaves;
        }
        return leaves;
    }
}