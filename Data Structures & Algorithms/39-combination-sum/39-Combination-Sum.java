class Solution {
  public List<List<Integer>> combinationSum(int[] candidates, int target) {

      List<List<Integer>> result=new ArrayList<>();

      int index=0;
      int sum=0;

      backTrack(index,candidates,new ArrayList<>(),result,sum,target);

      return result;
    }

  public void backTrack(int index,int[] candidates,List<Integer>current,List<List<Integer>> result,int sum,int target){

      if(sum==target){
        result.add(new ArrayList<>(current));
         return;
      }
    

      if(index== candidates.length || sum>target){
        return;
      }
    

    //Include 
    current.add(candidates[index]);
    sum+=candidates[index];
    backTrack(index,candidates,current,result,sum,target);

    //Exclude
    current.remove(current.size()-1);
    sum-=candidates[index];
    backTrack(index+1,candidates,current,result,sum,target);

    }

}