//checking if two binary trees are mirror images of each other.
//in curent code we are building two trees from same Tree and checking if they are mirror images of each other.
import java.util.*;
public class mirror_OF_Treee {

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    int[] arr = new int[n];
    for (int i = 0; i < n; i++) {
      arr[i] = sc.nextInt();
    }
    Node rootA = buildTree(arr);
    Node rootB = buildTree(arr);
   System.out.println( mirrorTree(rootA, rootB));
    
  }
  static class Node {
    int data;
    Node left;
    Node right;

    Node(int data) {
      this.data = data;
      this.left = null;
      this.right = null;
    }
  }
  public static Node buildTree(int[] arr) {
    if (arr.length == 0 || arr[0] == -1) {
      return null;
    }
    Node root = new Node(arr[0]);
    Queue<Node> queue = new LinkedList<>();
    queue.add(root);
    int i = 1;
    while (!queue.isEmpty() && i < arr.length) {
      Node current = queue.poll();
      if (arr[i] != -1) {
        current.left = new Node(arr[i]);
        queue.add(current.left);
      }
      i++;
      if (i < arr.length && arr[i] != -1) {
        current.right = new Node(arr[i]);
        queue.add(current.right);
      }
      i++;
    }
    return root;
  }
  public static boolean mirrorTree(Node rootA, Node rootB) {
    if (rootA == null && rootB == null) {
      return true;
    }
    if (rootA == null || rootB == null) {
      return false;
    }

     if(rootA.data != rootB.data){
        return false;
     }

    return mirrorTree(rootA.left, rootB.right) && mirrorTree(rootA.right, rootB.left);
}
}