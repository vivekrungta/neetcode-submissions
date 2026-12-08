class Solution {
    public String predictPartyVictory(String senate) {
        Queue<Integer> r = new LinkedList<>();
        Queue<Integer> d = new LinkedList<>();
        int n = senate.length();
        for(int i=0;i<n;i++){
            if(senate.charAt(i)=='R'){
                r.add(i);
            } else {
                d.add(i);
            }
        }
        while(!r.isEmpty() && !d.isEmpty()){
            int rad = r.poll();
            int dar = d.poll();
            if(rad<dar){
                r.add(n+rad);
            } else {
                d.add(n+dar);
            }
        }
        return d.isEmpty()?"Radiant":"Dire";
    }
}