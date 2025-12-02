package TrieTrees;

import java.util.TreeMap;

public class insrtionINTrie {
  public static void main(String[] args) {

  }

  public TrieNode insertion(TrieNode root, String word) {
    if (root == null) {
      root = new TrieNode();
    }

    TrieNode currNode = root;
    for (int i = 0; i < word.length(); i++) {
      char ch = word.charAt(i);
      int ind = ch - 'a';
      if (currNode.next[ind] == null) {
        currNode.next[ind] = new TrieNode();

      }
      currNode = currNode.next[ind];

    }
    currNode.isEndOfWord = true;
    return root;

  }
  public boolean search(TrieNode root, String word) {
    if (root == null) {
      return false;
    }
    TrieNode currentNode=root;
    for(int i=0;i<word.length();i++){
      char ch = word.charAt(i);
      int ind = ch - 'a';

      if(currentNode.next[ind]==null){
        return false;
      }
      currentNode = currentNode.next[ind];

    }
   
     
    return currentNode.isEndOfWordc;
    
    

  }

  public static class TrieNode {
    TrieNode[] next;
    boolean isEndOfWord;

    TrieNode() {
      next = new TrieNode[26];
      isEndOfWord = false;
    }
  }
}
