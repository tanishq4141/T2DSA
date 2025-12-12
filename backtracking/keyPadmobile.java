import java.util.*;
public class keyPadmobile {

  public static void main(String[] args) {
    
  }

  public static ArrayList<ArrayList<String>> helper(int[]arr,int pos,int charpos){

    

    helper(arr, pos+1,0);
    helper(arr, pos+1,1);
    helper(arr, pos+1,2);


  }
  
}
