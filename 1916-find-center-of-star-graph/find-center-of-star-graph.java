class Solution {
    public int findCenter(int[][] edges) {
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i=0;i<edges.length;i++){
            for(int j=0;j<edges[i].length;j++){
                int x = edges[i][j];
                map.put(x,map.getOrDefault(x,0)+1);
            }
        }
        for(int key:map.keySet()){
            if(map.get(key) == edges.length){
                return key;
            }
        }
        return -1;
    }
}