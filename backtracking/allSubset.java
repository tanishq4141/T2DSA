import java.util.*;

public class allSubset {

  public static void main(String[] args) {
    int[] a = {1, 2, 3,4};

        ArrayList<ArrayList<Integer>> ans = new ArrayList<>();
        ans.add(new ArrayList<>()); 

        helper(a, 0, ans);

        System.out.println(ans);
    
  }


  static public void helper(int[]a,int pos,ArrayList<ArrayList<Integer>> ans ){


    if (pos == a.length) return;
    


    
      ArrayList<ArrayList<Integer>> temp=new ArrayList<>();


      for(int i=0;i<ans.size();i++){
        ArrayList<Integer> t=new ArrayList<>(ans.get(i));
        t.add(a[pos]);

        temp.add(t);
        
        
      }
      ans.addAll(temp);

    



    helper(a, pos+1, ans);
    //helper(a, pos+1, ans, false);

    
    

    
  }
}