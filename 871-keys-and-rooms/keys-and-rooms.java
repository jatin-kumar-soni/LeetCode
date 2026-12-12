class Solution {
    public boolean canVisitAllRooms(List<List<Integer>> rooms) {
        boolean visited[] = new boolean[rooms.size()];
        //visited[0] = true;
       dfs(rooms, visited, 0);
        for (int i = 0; i < visited.length; i++) {
            if (visited[i] == false) {
                return false;
            }
        }
        return true;

    }

    void dfs(List<List<Integer>> rooms, boolean visited[], int i) {
        visited[i] = true;
        for (int neib : rooms.get(i)) {
            if (i == neib) {
                continue;
            }
            if (!visited[neib]) {
                dfs(rooms, visited, neib);
            }
        }
    }
}