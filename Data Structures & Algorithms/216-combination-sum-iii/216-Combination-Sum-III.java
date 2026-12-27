class Solution {
  public List<List<Integer>> combinationSum3(int k, int n) {

    List<List<Integer>> result = new ArrayList<>();

    int[] arr = {1,2,3,4,5,6,7,8,9};

     backTrack(0, arr, new ArrayList<>(), result,0,k,n);

     return result ;

  }

  public void backTrack(int index,int[] arr,List<Integer> current,List<List<Integer>> result,int sum,int k,int n){


      if(current.size()==k){
        if(sum==n){
         result.add(new ArrayList<>(current));
        }
        return ;
      }

//if we are already at the index ==9 then or sum is grater than n
      if(index==arr.length || sum>n){
        return;
      }

//include
      current.add(arr[index]);
      sum += arr[index];
      backTrack(index+1,arr,current,result,sum,k,n);

//Exclude
      current.remove(current.size()-1);
      sum -= arr[index];
      backTrack(index+1,arr,current,result,sum,k,n);
     


    }
}