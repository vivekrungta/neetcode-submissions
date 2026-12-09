class Solution {
    public double[] calcEquation(List<List<String>> equations, double[] values, List<List<String>> queries) {
        Map<String,Map<String,Double>> mp = new HashMap<>();
        for(int i=0;i<values.length;i++){
            mp.putIfAbsent(equations.get(i).get(0),new HashMap<>());
            mp.get(equations.get(i).get(0)).put(equations.get(i).get(1),values[i]);
            mp.putIfAbsent(equations.get(i).get(1),new HashMap<>());
            mp.get(equations.get(i).get(1)).put(equations.get(i).get(0),1.0/values[i]);
        }
        double res[] = new double[queries.size()];
        for(int i=0;i<queries.size();i++){
            res[i]=helper(mp,queries.get(i).get(0),queries.get(i).get(1),new HashSet<>());
        }  
        return res;   
    }

    public double helper(Map<String,Map<String,Double>> mp, String start, String end, Set<String> visited){
        if(!mp.containsKey(start) || !mp.containsKey(end)) return -1.0;
        if(mp.get(start).containsKey(end)) return mp.get(start).get(end);
        visited.add(start);
        double res = -1.0;
        for(String key:mp.get(start).keySet()){
            if(!visited.contains(key)){
                double temp = helper(mp,key,end,visited);
                if(temp!=-1.0){
                    res=temp*mp.get(start).get(key);
                    break;
                }
            }
        }

        return res;
    }
}