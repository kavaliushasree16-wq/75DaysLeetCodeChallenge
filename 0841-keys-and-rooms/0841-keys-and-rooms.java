class Solution {
    public boolean canVisitAllRooms(List<List<Integer>> rooms) {
        int n=rooms.size();
        Queue<Integer> q=new LinkedList<>();
        boolean[] visited=new boolean[n];
        visited[0]=true;
        q.offer(0);
        while(!q.isEmpty()){
            int room=q.poll();
            for(int key:rooms.get(room)){
                if(!visited[key]){
                    visited[key]=true;
                    q.offer(key);
                }
            }
        }
        for(boolean v:visited){
            if(!v){
                return false;
            }
        }
        return true;
    }
}