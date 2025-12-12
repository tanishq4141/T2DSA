import java.util.*;
public class allSubsetWith_K {


  public static void main(String[] args) {
    int[] a = {1, 2, 3,4};

        ArrayList<ArrayList<Integer>> ans = new ArrayList<>();
        ans.add(new ArrayList<>()); 

        

        System.out.println(ans);
    
  }


  static public void helper(int[]a,int pos,ArrayList<ArrayList<Integer>> ans, ArrayList<Integer> current){



    current.add(a[pos]);

    
    helper(a, pos, ans, current);

    current.remove(current.size() - 1);

    helper(a, pos, ans, current);



    
  }
}
