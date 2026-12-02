import java.util.*;
class Solution {
    List<List<Integer>> graph;
    boolean [] visited;

    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        graph = new ArrayList<>();
        visited = new boolean[n];

        for(int i = 0; i<n; i++){
            graph.add(new ArrayList<>());
        }

        for( List<Integer> pair: pairs){
            int u = pair.get(0);
            int v = pair.get(1);

            graph.get(u).add(v);
            graph.get(v).add(u);
        }
        char[] result = s.toCharArray();

        for( int i = 0; i< n ; i++){
            if(!visited[i]){
                List<Integer> indices = new ArrayList<>();
                dfs(i, indices);

                List<Character>  chars = new ArrayList<>();
                for( int index: indices){
                    chars.add(result[index]);
                }
                Collections.sort(indices);
                Collections.sort(chars);

                for(int j = 0; j<indices.size(); j++){
                    result[indices.get(j)] = chars.get(j);
                }
            }
        }    
            return new String(result);   
    } 
    private void dfs(int node, List<Integer> indices){
        visited[node] =  true;
        indices.add(node);
        for(int neighbor: graph.get(node)){
            if( !visited[neighbor]){
                dfs(neighbor, indices);
            }
        }
    }
}