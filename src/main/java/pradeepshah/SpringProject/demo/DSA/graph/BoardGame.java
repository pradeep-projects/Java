package pradeepshah.SpringProject.demo.DSA.graph;

import java.util.*;

/**
 * board = [["o","a","a","n"],["e","t","a","e"],["i","h","k","r"],["i","f","l","v"]],
 * words = ["oath","pea","eat","rain"]
 * output: ["oath", "eat"]
 * timeComplexity:Overall:
 *
 * 🕒 Time Complexity = O(N × L + R × C × 4^L) (worst case)
 *
 * But in practical or average scenarios:
 *
 * ≈ O(N × L + R × C × L)
 *
 * spaceComplexity:
 * Trie: O(N × L) (for storing all words)
 *
 * Visited matrix: O(R × C)
 *
 * Recursion stack: O(L) (max word length during DFS)
 */
class BoardGame {
    int[] dx = {0,0,1,-1};
    int[] dy = {-1,1,0,0};
    class Node{
        public char s;
        public String word;
        public Map<Character, Node> children;
        public boolean isTerminal;
        Node(char ch){
            word = "";
            isTerminal = false;
            children = new HashMap<>();
            this.s = ch;
        }
    }
    public class Trie{
        public Node root;
        Trie(){
            root = new Node('\0');
        }
        void addWord(String word){
            Node temp = root;
            for(char ch : word.toCharArray()){
                if(!temp.children.containsKey(ch)){
                    temp.children.put(ch, new Node(ch));
                }
                temp = temp.children.get(ch);
            }
            temp.isTerminal = true;
            temp.word = word;
        }
    }

    void dfs(char[][] board, Node node, int r, int c, int i, int j, boolean[][] visited, List<String> result){

        char ch = board[i][j];
        if(!node.children.containsKey(ch)){
            return;
        }
        visited[i][j] = true;
        node = node.children.get(ch);
        if(node.isTerminal){
            result.add(node.word);
            node.isTerminal = false;
        }
        for(int k = 0;k<4; k++){
            int xi = i + dx[k];
            int yi = j + dy[k];
            if(xi >= 0 && xi < r && yi >= 0 && yi < c && !visited[xi][yi]){
                dfs(board, node, r, c, xi, yi, visited, result);
            }
        }
        visited[i][j] = false;
        return;
    }

    public List<String> findWords(char[][] board, String[] words) {
        Trie trie = new Trie();
        for(String word : words){
            trie.addWord(word);
        }
        int r  = board.length;
        int c = board[0].length;
        List<String> result = new ArrayList<>();
        boolean[][] visited = new boolean[r][c];
        for(int i=0;i<r;i++){
            for(int j=0;j<c;j++){
                dfs(board, trie.root, r, c, i, j, visited, result);
            }
        }
        return result;
    }
}